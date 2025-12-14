package com.library.model;

import com.library.constants.AccountStatus;

public abstract class Account {
    private String id;
    private String name;
    private AccountStatus status;

    public Account(String id, String name) {
        this.id = id;
        this.name = name;
        this.status = AccountStatus.ACTIVE;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}