package com.library.model;

import com.library.service.NotificationObserver;
import java.util.ArrayList;
import java.util.List;

public class Patron extends Account implements NotificationObserver {
    private List<BookItem> borrowedBooks;

    public Patron(String id, String name) {
        super(id, name);
        this.borrowedBooks = new ArrayList<>();
    }

    public void addBorrowedBook(BookItem book) {
        borrowedBooks.add(book);
    }

    public void removeBorrowedBook(BookItem book) {
        borrowedBooks.remove(book);
    }

    @Override
    public void update(String message) {
        System.out.println(">>> NOTIFICATION for " + getName() + ": " + message);
    }
}