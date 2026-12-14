package com.example.physicalmusicstore.app.cart.dto;

import com.example.physicalmusicstore.app.cart.entity.CartItem;
import com.example.physicalmusicstore.app.product.entity.Product;

public record CartItemResponse(
    Product product,
    Integer pieces
) {
    public CartItemResponse(CartItem item) {
        this(item.getProduct(), item.getPieces());
    }
}
