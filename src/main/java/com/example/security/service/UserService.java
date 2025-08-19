package com.example.security.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.security.model.User;
import com.example.security.repository.UserRepo;
import org.springframework.stereotype.Service;

@Service

public class UserService {

    private final UserRepo userRepo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, BCryptPasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public User saveUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return this.userRepo.save(user);
    }
}
