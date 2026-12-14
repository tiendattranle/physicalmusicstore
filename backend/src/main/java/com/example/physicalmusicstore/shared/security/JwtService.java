package com.example.physicalmusicstore.shared.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.user.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service 
public class JwtService {

    private final long EXPIRATION_TIME = 60 * 60 * 1000;
    private final SecretKey key;

    public JwtService(@Value("${jwt.key}") String secret) {
        this.key = Keys.hmacShaKeyFor(
            Decoders.BASE64.decode(secret)
        );
    }

    public String generateToken(User user) {
        Date now = new Date();

        return Jwts.builder()
                   .subject(user.getId().toString())
                   .claim("role", user.getRole())
                   .issuedAt(now)
                   .expiration(new Date(now.getTime() + EXPIRATION_TIME))
                   .signWith(this.key)
                   .compact();
    }

    public Claims extractClaims(String token) {
        return Jwts.parser()
                   .verifyWith(this.key)
                   .build()
                   .parseSignedClaims(token)
                   .getPayload();
    }
}
