package com.example.physicalmusicstore.app.user.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.user.dto.UserResponse;
import com.example.physicalmusicstore.app.user.dto.UsersResponse;
import com.example.physicalmusicstore.app.user.entity.User;
import com.example.physicalmusicstore.app.user.repository.UserRepository;
import com.example.physicalmusicstore.exception.ResourceNotFoundException;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse getOneById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> 
                new ResourceNotFoundException("User not found"));
        return new UserResponse(
            user.getId(),
            user.getFullName(),
            user.getRole()
        );
    }

    public UsersResponse getAll() {
        List<User> users = userRepository.findAll();
        return new UsersResponse(users);
    }
}