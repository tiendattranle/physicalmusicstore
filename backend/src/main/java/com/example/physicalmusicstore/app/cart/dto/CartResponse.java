package com.example.physicalmusicstore.app.cart.dto;

import java.util.List;

public record CartResponse(
    Long cartId,
    Long totalItems,
    List<CartItemResponse> items
) {}
