package com.example.bookstoreonline.service;

import com.example.bookstoreonline.model.Book;

import java.util.List;

public interface BookService {
    Book save(Book book);

    List<Book> findAll();
}
