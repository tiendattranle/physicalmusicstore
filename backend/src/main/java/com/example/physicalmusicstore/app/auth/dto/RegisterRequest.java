package com.example.physicalmusicstore.app.auth.dto;

public record RegisterRequest (
    String username,
    String password,
    String cfmPassword,
    String firstName,
    String lastName,
    String role
) {}
