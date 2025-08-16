package com.example.spring_ecommerce.repository;

import com.example.spring_ecommerce.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book,String> {
    Optional<Book> findByTitle(String name);
}
