package com.library;

import com.library.factory.AccountFactory;
import com.library.model.*;
import com.library.service.impl.TitleSearchStrategy;
import com.library.system.LibrarySystem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Library System Starting ===");

        LibrarySystem library = LibrarySystem.getInstance();

        // 1. Create Branches
        LibraryBranch mainBranch = new LibraryBranch("B1", "Main Branch");
        library.addBranch(mainBranch);

        // 2. Add Books to Branch
        BookItem b1 = new BookItem("ISBN-1", "Clean Code", "Robert Martin", "2008", "BAR-001", "B1");
        BookItem b2 = new BookItem("ISBN-1", "Clean Code", "Robert Martin", "2008", "BAR-002", "B1"); // Copy 2
        mainBranch.addBook(b1);
        mainBranch.addBook(b2);

        // 3. Create Patrons using Factory
        Patron john = (Patron) AccountFactory.createAccount("PATRON", "U1", "John Doe");
        Patron jane = (Patron) AccountFactory.createAccount("PATRON", "U2", "Jane Smith");
        library.addPatron(john);
        library.addPatron(jane);

        // 4. Test Search (Strategy)
        System.out.println("\n-- Searching for 'Clean' --");
        library.setSearchStrategy(new TitleSearchStrategy());
        List<Book> results = library.search("Clean");
        for(Book b : results) {
            System.out.println("Found: " + b.getTitle());
        }

        // 5. Checkout Flow
        System.out.println("\n-- Checkout Process --");
        library.checkoutBook("U1", "BAR-001", "Main Branch"); // John takes Copy 1

        // 6. Reservation Flow
        System.out.println("\n-- Reservation Process --");
        // Jane wants the book, but pretends copy 2 is missing, so she reserves ISBN-1
        library.reserveBook("ISBN-1", "U2");

        // John returns the book -> Should notify Jane
        System.out.println("\n-- Return Process --");
        library.returnBook("U1", "BAR-001", "Main Branch");
    }
}