package com.library.model;

import com.library.constants.BookStatus;

// Represents a physical copy on the shelf
public class BookItem extends Book {
    private String barcode;
    private BookStatus status;
    private String branchId; // Multi-branch support

    public BookItem(String isbn, String title, String author, String year, String barcode, String branchId) {
        super(isbn, title, author, year);
        this.barcode = barcode;
        this.branchId = branchId;
        this.status = BookStatus.AVAILABLE;
    }

    public boolean checkout() {
        if (this.status == BookStatus.AVAILABLE) {
            this.status = BookStatus.LOANED;
            return true;
        }
        return false;
    }

    public void updateStatus(BookStatus newStatus) {
        this.status = newStatus;
    }

    public String getBarcode() { return barcode; }
    public BookStatus getStatus() { return status; }
}