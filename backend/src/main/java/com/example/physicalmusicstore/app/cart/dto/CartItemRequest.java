package com.example.physicalmusicstore.app.cart.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CartItemRequest (
    @NotNull 
    Long cartId,

    @NotNull 
    Long productId,

    @Min(1)
    @Max(4)
    Integer pieces
) {}
