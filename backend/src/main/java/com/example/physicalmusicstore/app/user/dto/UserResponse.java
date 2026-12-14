package com.example.physicalmusicstore.app.user.dto;

import com.example.physicalmusicstore.app.user.entity.User;

public record UserResponse(
    Long id,
    String fullname,
    String role
) {
    public UserResponse(User user) {
        this(
            user.getId(),
            user.getFullName(),
            user.getRole()
        );
    }
}