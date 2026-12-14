package com.example.physicalmusicstore.app.user.dto;

import java.util.List;

import com.example.physicalmusicstore.app.user.entity.User;

public record UsersResponse(
    List<UserResponse> users,
    Long totalRecords
) {
    public UsersResponse(List<User> users) {
        this(
            users == null
                ? List.of()
                : users.stream().map(
                        user -> new UserResponse(user)
                    ).toList(),
            users != null ? (long) users.size() : 0L
        );
    }
}