package com.library.factory;

import com.library.model.Account;
import com.library.model.Patron;

public class AccountFactory {
    public static Account createAccount(String type, String id, String name) {
        if (type.equalsIgnoreCase("PATRON")) {
            return new Patron(id, name);
        }
        // Easy to add "LIBRARIAN" or "ADMIN" later
        throw new IllegalArgumentException("Unknown Account Type");
    }
}