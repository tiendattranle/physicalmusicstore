package com.example.physicalmusicstore.app.cart.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.physicalmusicstore.app.cart.dto.CartItemRequest;
import com.example.physicalmusicstore.app.cart.dto.CartResponse;
import com.example.physicalmusicstore.app.cart.facade.CartFacade;
import com.example.physicalmusicstore.shared.security.SecurityUtils;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    
    private final CartFacade cartFacade;
    private final SecurityUtils securityUtils;

    public CartController(
        CartFacade cartFacade,
        SecurityUtils securityUtils
    ) {
        this.cartFacade = cartFacade;
        this.securityUtils = securityUtils;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CartResponse getByUserId() {
        Long id = this.securityUtils.getCurrentUserId();

        return this.cartFacade.getByUserId(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CartResponse addCartItem(@Valid @RequestBody CartItemRequest item) {
        return this.cartFacade.addItem(item);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CartResponse editCartItem(@Valid @RequestBody CartItemRequest item) {
        return this.cartFacade.editItem(item);
    }

    @DeleteMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CartResponse deleteCartItem(@Valid @RequestBody CartItemRequest item) {
        return this.cartFacade.deleteItem(item);
    }
}
