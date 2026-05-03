package com.BookStoreApp.api.repository;

import com.BookStoreApp.api.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Long> {
}
