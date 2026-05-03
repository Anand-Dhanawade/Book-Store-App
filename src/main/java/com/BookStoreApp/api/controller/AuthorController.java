package com.BookStoreApp.api.controller;

import com.BookStoreApp.api.model.Author;
import com.BookStoreApp.api.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping("/hi")
    public String test(){
        return "Welcome";
    }

//    @PostMapping
//    public Author createAuthor(@RequestBody Author author){
//        return authorService.createAuthor(author);
//    }

    @GetMapping
    public List<Author> readAllAuthor(){
        return authorService.readAllAuthor();
    }

    @GetMapping("/{authorId}")
    public Author readAuthor(@PathVariable long authorId){
        return authorService.readAuthor(authorId);
    }
    @PutMapping("/update/{authorId}")
    public Author updateAuthor(@PathVariable long authorId,@RequestBody Author author){
        return authorService.updateAuthor(authorId,author);
    }
    @DeleteMapping("/delete/{authorId}")
    public String deleteAuthor(@PathVariable long authorId){
        return authorService.deleteAuthor(authorId);
    }
}
