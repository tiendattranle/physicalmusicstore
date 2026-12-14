package com.example.physicalmusicstore.app.auth.dto;

public record LoginRequest (
    String username,
    String password
) {}
