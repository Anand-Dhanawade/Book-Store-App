package com.BookStoreApp.api.service.impl;

import com.BookStoreApp.api.repository.AuthorRepository;
import com.BookStoreApp.api.repository.BookRepository;
import com.BookStoreApp.api.model.Author;
import com.BookStoreApp.api.model.Book;
import com.BookStoreApp.api.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private AuthorRepository authorRepository;

@Autowired
private BookRepository bookRepository;
    @Override
    public Book createBook(long authorId, Book book) {
        Author author = authorRepository.findById(authorId).get();
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    @Override
    public List<Book> readAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book readBook(long bookId) {
        return bookRepository.findById(bookId).get();
    }

    @Override
    public String removeBook(long bookId) {
        bookRepository.deleteById(bookId);
        return "Book removed successfully";
    }
}
