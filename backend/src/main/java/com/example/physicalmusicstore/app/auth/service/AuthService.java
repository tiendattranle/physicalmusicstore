package com.example.physicalmusicstore.app.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.auth.dto.LoginRequest;
import com.example.physicalmusicstore.app.auth.dto.RegisterRequest;
import com.example.physicalmusicstore.app.user.entity.User;
import com.example.physicalmusicstore.app.user.repository.UserRepository;
import com.example.physicalmusicstore.exception.BadRequestException;

@Service 
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User login(LoginRequest request) {
        User user = this.userRepository.findByUsername(request.username())
            .orElse(null);
        System.out.println(user);
        if (user == null 
            || !passwordEncoder.matches(request.password(), user.getHashPassword())
        ) {
            throw new BadRequestException("Invalid credentials");
        }
        
        return user;
    }

    public User register(RegisterRequest request) {
        
        boolean userExists = this.userRepository.existsByUsername(request.username());

        if (!userExists) {
            throw new BadRequestException("Username already exists");
        }

        if (!request.password().equals(request.cfmPassword())) {
            throw new BadRequestException("Passwords do not match");
        }

        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setUsername(request.username());
        user.setHashPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());

        user = this.userRepository.save(user);

        return user;
    }
}
