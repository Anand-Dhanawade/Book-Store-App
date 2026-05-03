package com.BookStoreApp.api.service;

import com.BookStoreApp.api.dto.SignUpDto;
import com.BookStoreApp.api.model.Author;

import java.util.List;

public interface AuthorService {
    Author createAuthor(SignUpDto signUpDto);

    List<Author> readAllAuthor();

    Author readAuthor(long authorId);

    Author updateAuthor(long authorId, Author author);

    String deleteAuthor(long authorId);
}
