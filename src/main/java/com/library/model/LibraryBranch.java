package com.library.model;

import java.util.ArrayList;
import java.util.List;

public class LibraryBranch {
    private String branchId;
    private String name;
    private List<BookItem> inventory;

    public LibraryBranch(String branchId, String name) {
        this.branchId = branchId;
        this.name = name;
        this.inventory = new ArrayList<>();
    }

    public void addBook(BookItem book) {
        inventory.add(book);
    }

    public List<BookItem> getInventory() {
        return inventory;
    }

    public String getName() { return name; }
}