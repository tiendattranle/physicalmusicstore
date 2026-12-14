package com.example.physicalmusicstore.app.auth.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.physicalmusicstore.app.auth.facade.AuthFacade;
import com.example.physicalmusicstore.app.auth.dto.AuthResponse;
import com.example.physicalmusicstore.app.auth.dto.LoginRequest;
import com.example.physicalmusicstore.app.auth.dto.RegisterRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private final AuthFacade authFacade;

    public AuthController(AuthFacade authFacade) {
        this.authFacade = authFacade;
    }

    @PostMapping(
        path = "/login",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public AuthResponse login(@RequestBody LoginRequest request) {
        return this.authFacade.login(request);
    }

    @PostMapping(
        path = "/register",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return this.authFacade.register(request);
    }
}
