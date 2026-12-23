package tn.iit.library.book.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tn.iit.library.book.model.*;
import tn.iit.library.book.repository.*;

@Component
public class DataInitializer implements CommandLineRunner {
    private final AuthorRepository authors;
    private final BookRepository books;

    public DataInitializer(AuthorRepository authors, BookRepository books) {
        this.authors = authors;
        this.books = books;
    }

    @Override
    public void run(String... args) {
        Author martin = authors.save(new Author("Robert C. Martin"));
        books.save(new Book("Clean Code", 2008, martin));
        books.save(new Book("Clean Architecture", 2017, martin));
    }
}