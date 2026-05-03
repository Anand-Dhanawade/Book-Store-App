package com.BookStoreApp.api.dao.impl;

import com.BookStoreApp.api.dao.AuthorDao;
import com.BookStoreApp.api.model.Author;
import com.BookStoreApp.api.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class AuthorDaoImpl implements AuthorDao {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public Author findById(long authorId) {
        return authorRepository.findById(authorId).orElseThrow(null);
    }

    @Override
    public void delete(Author author) {
        authorRepository.delete(author);
    }
}
