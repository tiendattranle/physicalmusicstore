package com.example.physicalmusicstore.shared.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.example.physicalmusicstore.exception.UnauthorizedException;

@Component 
public class SecurityUtils {

    public Long getCurrentUserId() {
        Authentication authentication
                    = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("User is not authenticated");
        }

        return (Long) authentication.getPrincipal();
    }

    public String getCurrentUserRole() {
        Authentication authentication
                    = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        
        return authentication.getAuthorities()
                             .stream()
                             .findFirst()
                             .map(GrantedAuthority::getAuthority)
                             .orElse(null);
    }

    public boolean isAdmin() {
        Authentication authentication
                    = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities()
                             .stream()
                             .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))
                             ;
    }
    
    public boolean isUser() {
        Authentication authentication
                    = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities()
                             .stream()
                             .anyMatch(auth -> auth.getAuthority().equals("ROLE_USER"))
                             ;
    }
    
    public boolean isSeller() {
        Authentication authentication
                    = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities()
                             .stream()
                             .anyMatch(auth -> auth.getAuthority().equals("ROLE_SELLER"))
                             ;
    }
}
