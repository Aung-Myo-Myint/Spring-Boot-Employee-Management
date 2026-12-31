package com.example.employee.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.employee.entities.User;
import com.example.employee.repository.UserRepository;

@Service // same component scan as @Component, labeled for business logic
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(User user) {
        String normalPassword = user.getPassword();


        String hashed = passwordEncoder.encode(normalPassword);
        user.setPassword(hashed);

        userRepository.register(user);
        return "User registered";
    }
}
