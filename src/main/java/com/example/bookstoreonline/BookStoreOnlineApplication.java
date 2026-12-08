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
            Book book = new Book(
                    null,
                    "Clean Code",
                    "Robert C. Martin",
                    "9780132350884",
                    new BigDecimal("25.99"),
                    "A handbook of agile software craftsmanship",
                    "clean-code.jpg"
            );

            bookService.save(book);

            System.out.println("All books: " + bookService.findAll());
        };
    }
}
