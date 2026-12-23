package tn.iit.library.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.library.book.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    boolean existsByName(String name);
}