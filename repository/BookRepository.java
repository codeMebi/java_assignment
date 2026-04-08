package org.example.library.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.example.library.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
