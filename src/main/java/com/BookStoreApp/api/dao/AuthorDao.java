package com.BookStoreApp.api.dao;

import com.BookStoreApp.api.model.Author;

import java.util.List;

public interface AuthorDao {
    Author save(Author author);

    List<Author> findAll();

    Author findById(long authorId);

    void delete(Author author);
}
