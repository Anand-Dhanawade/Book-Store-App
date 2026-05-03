package com.BookStoreApp.api.service;

import com.BookStoreApp.api.dto.SignUpDto;
import com.BookStoreApp.api.dto.UserDto;

public interface AuthService {
    UserDto registerUser(SignUpDto signUpDto);
}
