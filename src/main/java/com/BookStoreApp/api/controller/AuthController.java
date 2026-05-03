package com.BookStoreApp.api.controller;

import com.BookStoreApp.api.dto.SignUpDto;
import com.BookStoreApp.api.dto.UserDto;
import com.BookStoreApp.api.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
public class AuthController {
    @Autowired
    private AuthService authService;

//    @Autowired
//    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<UserDto> registerUser(@RequestBody SignUpDto signUpDto){
        UserDto userDto=authService.registerUser(signUpDto);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }
}
