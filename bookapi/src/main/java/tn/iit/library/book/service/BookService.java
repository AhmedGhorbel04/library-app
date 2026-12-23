package tn.iit.library.book.service;

import java.util.List;
import org.springframework.stereotype.Service;
import tn.iit.library.book.dto.BookDTO;
import tn.iit.library.book.exception.ResourceNotFoundException;
import tn.iit.library.book.model.*;
import tn.iit.library.book.repository.*;

@Service
public class BookService {
    private final BookRepository books;
    private final AuthorRepository authors;

    public BookService(BookRepository books, AuthorRepository authors) {
        this.books = books;
        this.authors = authors;
    }

    public List<BookDTO> findAll() {
        return books.findAll().stream().map(this::toDTO).toList();
    }

    public BookDTO findById(Long id) {
        return toDTO(find(id));
    }

    public BookDTO create(BookDTO dto) {
        Book book = new Book(dto.getTitle(), dto.getYear(), findAuthor(dto.getAuthorId()));
        return toDTO(books.save(book));
    }

    public BookDTO update(Long id, BookDTO dto) {
        Book book = find(id);
        book.setTitle(dto.getTitle());
        book.setYear(dto.getYear());
        book.setAuthor(findAuthor(dto.getAuthorId()));
        return toDTO(books.save(book));
    }

    public void delete(Long id) {
        books.delete(find(id));
    }

    private Book find(Long id) {
        return books.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book " + id + " not found"));
    }

    private Author findAuthor(Long id) {
        return authors.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author " + id + " not found"));
    }

    private BookDTO toDTO(Book b) {
        return new BookDTO(b.getId(), b.getTitle(), b.getYear(),
                b.getAuthor().getId(), b.getAuthor().getName());
    }
}