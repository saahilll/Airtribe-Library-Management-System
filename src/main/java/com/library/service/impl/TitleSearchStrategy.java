package com.library.service.impl;

import com.library.model.Book;
import com.library.service.SearchStrategy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TitleSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(String query, List<Book> books) {
        List<Book> results = new ArrayList<>();
        Set<String> foundIsbns = new HashSet<>(); // Set to track uniqueness

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(query.toLowerCase())) {
                if (!foundIsbns.contains(b.getIsbn())) {
                    results.add(b);
                    foundIsbns.add(b.getIsbn());
                }
            }
        }
        return results;
    }
}