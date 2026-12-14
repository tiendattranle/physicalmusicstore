package com.example.physicalmusicstore.app.product.dto;

import java.math.BigDecimal;

public record ProductRequest (
    Long id,
    String name,
    String artist,
    BigDecimal price,
    String description,
    Integer stock,
    Long categoryId,
    String imageUrl
) {}
