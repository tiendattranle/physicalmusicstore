package com.example.physicalmusicstore.app.user.facade;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.user.dto.UserResponse;
import com.example.physicalmusicstore.app.user.dto.UsersResponse;
import com.example.physicalmusicstore.app.user.service.UserService;

@Service
public class UserFacade {
    private final UserService userService;

    public UserFacade(UserService userService) {
        this.userService = userService;
    }

    public UserResponse getOneById(Long id) {
        return userService.getOneById(id);
    }

    public UsersResponse getAll() {
        return userService.getAll();
    }
}
