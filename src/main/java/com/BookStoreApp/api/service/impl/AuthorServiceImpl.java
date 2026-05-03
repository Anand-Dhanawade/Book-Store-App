package com.BookStoreApp.api.service.impl;

import com.BookStoreApp.api.dao.AuthorDao;
import com.BookStoreApp.api.dto.SignUpDto;
import com.BookStoreApp.api.model.Author;
import com.BookStoreApp.api.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorDao authorDao;

    @Override
    public Author createAuthor(SignUpDto signUpDto) {
        Author author=new Author();
        author.setAuthorName(signUpDto.getUserName());

       return authorDao.save(author);
    }

    @Override
    public List<Author> readAllAuthor() {
        return authorDao.findAll();
    }

    @Override
    public Author readAuthor(long authorId) {
        return authorDao.findById(authorId);
    }

    @Override
    public Author updateAuthor(long authorId, Author author) {
        Author author1 = authorDao.findById(authorId);
        author1.setAuthorName(author.getAuthorName());
        author1.setBio(author.getAuthorName());
        return authorDao.save(author1);
    }

    @Override
    public String deleteAuthor(long authorId) {
      Author author = authorDao.findById(authorId);
        authorDao.delete(author);
      return "Deleted Successfully";
    }
}
