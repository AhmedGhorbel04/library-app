package tn.iit.library.book.service;

import java.util.List;
import org.springframework.stereotype.Service;
import tn.iit.library.book.dto.AuthorDTO;
import tn.iit.library.book.exception.*;
import tn.iit.library.book.model.Author;
import tn.iit.library.book.repository.*;

@Service
public class AuthorService {
    private final AuthorRepository authors;
    private final BookRepository books;

    public AuthorService(AuthorRepository authors, BookRepository books) {
        this.authors = authors;
        this.books = books;
    }

    public List<AuthorDTO> findAll() {
        return authors.findAll().stream().map(this::toDTO).toList();
    }

    public AuthorDTO findById(Long id) {
        return toDTO(find(id));
    }

    public AuthorDTO create(AuthorDTO dto) {
        if (authors.existsByName(dto.getName())) {
            throw new ConflictException("Author already exists");
        }
        return toDTO(authors.save(new Author(dto.getName())));
    }

    public void delete(Long id) {
        Author author = find(id);
        if (books.existsByAuthorId(id)) {
            throw new ConflictException("Author " + id + " still has books");
        }
        authors.delete(author);
    }

    private Author find(Long id) {
        return authors.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author " + id + " not found"));
    }

    private AuthorDTO toDTO(Author a) {
        return new AuthorDTO(a.getId(), a.getName());
    }
}