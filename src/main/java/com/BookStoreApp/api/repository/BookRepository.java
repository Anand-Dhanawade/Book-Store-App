package com.BookStoreApp.api.repository;

import com.BookStoreApp.api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
