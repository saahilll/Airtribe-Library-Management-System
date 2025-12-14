package com.library.system;

import com.library.constants.BookStatus;
import com.library.model.*;
import com.library.service.SearchStrategy;
import com.library.service.impl.TitleSearchStrategy;

import java.util.*;

public class LibrarySystem {
    private static LibrarySystem instance;

    private Map<String, LibraryBranch> branches;
    private Map<String, Patron> patrons;

    // Reservation Queue: ISBN -> Queue of Patron IDs
    private Map<String, Queue<String>> reservationQueues;

    private SearchStrategy searchStrategy;

    private LibrarySystem() {
        branches = new HashMap<>();
        patrons = new HashMap<>();
        reservationQueues = new HashMap<>();
        this.searchStrategy = new TitleSearchStrategy(); // Default strategy
    }

    public static synchronized LibrarySystem getInstance() {
        if (instance == null) {
            instance = new LibrarySystem();
        }
        return instance;
    }

    public void addBranch(LibraryBranch branch) {
        branches.put(branch.getName(), branch);
    }

    public void addPatron(Patron patron) {
        patrons.put(patron.getId(), patron);
    }

    // --- Search Strategy Injection ---
    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
    }

    public List<Book> search(String query) {
        List<Book> allBooks = new ArrayList<>();
        for (LibraryBranch branch : branches.values()) {
            allBooks.addAll(branch.getInventory());
        }
        return searchStrategy.search(query, allBooks);
    }

    // --- Checkout Logic ---
    public boolean checkoutBook(String userId, String barcode, String branchName) {
        LibraryBranch branch = branches.get(branchName);
        Patron patron = patrons.get(userId);

        if (branch == null || patron == null) {
            System.out.println("Error: Invalid branch or user.");
            return false;
        }

        // Find the physical book
        BookItem bookToCheckout = null;
        for (BookItem b : branch.getInventory()) {
            if (b.getBarcode().equals(barcode)) {
                bookToCheckout = b;
                break;
            }
        }

        if (bookToCheckout != null && bookToCheckout.checkout()) {
            patron.addBorrowedBook(bookToCheckout);
            System.out.println("Success: " + patron.getName() + " checked out " + bookToCheckout.getTitle());
            return true;
        } else {
            System.out.println("Failure: Book is unavailable.");
            return false;
        }
    }

    // --- Return Logic with Reservation Notification ---
    public void returnBook(String userId, String barcode, String branchName) {
        LibraryBranch branch = branches.get(branchName);
        Patron patron = patrons.get(userId);

        BookItem bookToReturn = null;
        for (BookItem b : branch.getInventory()) {
            if (b.getBarcode().equals(barcode)) {
                bookToReturn = b;
                break;
            }
        }

        if (bookToReturn != null) {
            patron.removeBorrowedBook(bookToReturn);

            // CHECK RESERVATIONS
            Queue<String> queue = reservationQueues.get(bookToReturn.getIsbn());
            if (queue != null && !queue.isEmpty()) {
                String waitingPatronId = queue.poll();
                Patron waitingPatron = patrons.get(waitingPatronId);

                bookToReturn.updateStatus(BookStatus.RESERVED);
                // Notify the observer
                waitingPatron.update("The book '" + bookToReturn.getTitle() + "' is now available for you!");
                System.out.println("Book returned and held for reservation: " + waitingPatron.getName());
            } else {
                bookToReturn.updateStatus(BookStatus.AVAILABLE);
                System.out.println("Book returned to shelf.");
            }
        }
    }

    public void reserveBook(String isbn, String userId) {
        reservationQueues.putIfAbsent(isbn, new LinkedList<>());
        reservationQueues.get(isbn).add(userId);
        System.out.println("Reservation placed for user: " + userId);
    }
}