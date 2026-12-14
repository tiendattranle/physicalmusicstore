package com.example.physicalmusicstore.app.auth.facade;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.auth.dto.AuthResponse;
import com.example.physicalmusicstore.app.auth.dto.LoginRequest;
import com.example.physicalmusicstore.app.auth.dto.RegisterRequest;
import com.example.physicalmusicstore.app.auth.service.AuthService;
import com.example.physicalmusicstore.app.cart.service.CartService;
import com.example.physicalmusicstore.app.user.entity.User;
import com.example.physicalmusicstore.shared.security.JwtService;

import jakarta.transaction.Transactional;

@Service
public class AuthFacade {
    
    private final AuthService authService;
    private final CartService cartService;
    private final JwtService jwtService;

    public AuthFacade(
        AuthService authService,
        CartService cartService,
        JwtService jwtService
    ) {
        this.authService = authService;
        this.cartService = cartService;
        this.jwtService = jwtService;
    }

    public AuthResponse login(LoginRequest request) {
        User user = this.authService.login(request);
        return new AuthResponse(
            this.jwtService.generateToken(user),
            user.getId(),
            user.getFullName(),
            user.getRole()
        );
    }
    
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        User user = this.authService.register(request);

        this.cartService.createCart(user);
        
        return new AuthResponse(
            this.jwtService.generateToken(user),
            user.getId(),
            user.getFullName(),
            user.getRole()
        );
    }
}
