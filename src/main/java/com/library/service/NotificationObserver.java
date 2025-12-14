package com.library.service;

// Observer Pattern: For users waiting on reservations
public interface NotificationObserver {
    void update(String message);
}