package com.example.bookstoreonline.repository;

import com.example.bookstoreonline.model.Book;

import java.util.List;

public interface BookRepository {
    Book save(Book book);

    List<Book> findAll();
}
