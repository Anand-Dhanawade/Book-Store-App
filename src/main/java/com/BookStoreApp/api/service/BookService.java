package com.BookStoreApp.api.service;

import com.BookStoreApp.api.model.Book;

import java.util.List;

public interface BookService {
    Book createBook(long authorId, Book book);

    List<Book> readAllBooks();

    Book readBook(long bookId);

    String removeBook(long bookId);
}
