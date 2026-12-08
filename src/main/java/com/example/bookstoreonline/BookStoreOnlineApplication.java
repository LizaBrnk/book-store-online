package com.example.bookstoreonline;

import com.example.bookstoreonline.model.Book;
import com.example.bookstoreonline.service.BookService;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookStoreOnlineApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookStoreOnlineApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(BookService bookService) {
        return args -> {
            Book book = new Book();
            book.setTitle("Clean Code");
            book.setAuthor("Robert C. Martin");
            book.setIsbn("9780132350884");
            book.setPrice(new BigDecimal("25.99"));
            book.setDescription("A handbook of agile software craftsmanship");
            book.setCoverImage("clean-code.jpg");

            bookService.save(book);

            System.out.println("All books: " + bookService.findAll());
        };
    }
}
