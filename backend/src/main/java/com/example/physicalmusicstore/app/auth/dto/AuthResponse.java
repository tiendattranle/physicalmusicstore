package com.example.physicalmusicstore.app.auth.dto;

public record AuthResponse (
    String accessToken,
    Long id,
    String fullName,
    String role
) {}
