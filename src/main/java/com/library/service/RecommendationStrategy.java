package com.library.service;

import com.library.model.Book;
import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(String patronId, List<Book> allBooks);
}