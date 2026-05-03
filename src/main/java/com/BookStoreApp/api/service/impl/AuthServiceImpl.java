package com.BookStoreApp.api.service.impl;

import com.BookStoreApp.api.repository.AuthRepository;
import com.BookStoreApp.api.dto.SignUpDto;
import com.BookStoreApp.api.dto.UserDto;
import com.BookStoreApp.api.model.User;
import com.BookStoreApp.api.service.AuthService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
@Service
public class AuthServiceImpl implements AuthService, UserDetailsService {
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private AuthRepository userRepository;

    @Override
    public UserDto registerUser(SignUpDto signUpDto) {
        User userEntity = modelMapper.map(signUpDto, User.class);
        userEntity.setPassword(bCryptPasswordEncoder.encode(signUpDto.getPassword()));
        User savedUser = userRepository.save(userEntity);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email);
        return new org.springframework.security.core.userdetails.User(user.getUserEmail(),user.getPassword(), Collections.emptyList());
    }
}
