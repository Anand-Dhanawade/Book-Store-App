package com.BookStoreApp.api.controller;

import com.BookStoreApp.api.model.Book;
import com.BookStoreApp.api.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/{authorId}")
    public Book createBook(@PathVariable long authorId,@RequestBody Book book){
        return bookService.createBook(authorId,book);
    }
    @GetMapping
    public List<Book> readAllBooks(){
        return bookService.readAllBooks();
    }
    @GetMapping("/{bookId}")
    public Book readBook(@PathVariable long bookId){
        return bookService.readBook(bookId);
    }
    @DeleteMapping("/delete/{bookId}")
    public String removeBook(@PathVariable long bookId){
        return bookService.removeBook(bookId);
    }

}
