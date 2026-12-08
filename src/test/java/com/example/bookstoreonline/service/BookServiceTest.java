package com.example.bookstoreonline.service;

import com.example.bookstoreonline.model.Book;
import com.example.bookstoreonline.repository.BookRepository;
import com.example.bookstoreonline.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book(
                1L,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                new BigDecimal("25.99"),
                "A handbook of agile software craftsmanship",
                "clean-code.jpg"
        );
    }

    @Test
    void save_shouldReturnSavedBook() {
        when(bookRepository.save(book)).thenReturn(book);

        Book savedBook = bookService.save(book);

        assertEquals(book, savedBook);
        verify(bookRepository).save(book);
    }

    @Test
    void findAll_shouldReturnAllBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(book));

        List<Book> books = bookService.findAll();

        assertEquals(1, books.size());
        assertEquals(book, books.get(0));
        verify(bookRepository).findAll();
    }
}
