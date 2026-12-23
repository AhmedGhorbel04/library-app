package tn.iit.library.book.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.library.book.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorId(Long authorId);
    boolean existsByAuthorId(Long authorId);
}