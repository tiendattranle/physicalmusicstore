package com.example.physicalmusicstore.app.product.dto;

import java.math.BigDecimal;

import com.example.physicalmusicstore.app.category.entity.Category;
import com.example.physicalmusicstore.app.product.entity.Product;

public record ProductResponse (
    Long id,
    String name,
    String artist,
    BigDecimal price,
    String description,
    Integer stock,
    Category category,
    String imageUrl
) {
    public ProductResponse(Product product) {
        this(
            product.getId(),
            product.getName(),
            product.getArtist(),
            product.getPrice(),
            product.getDescription(),
            product.getStock(),
            product.getCategory(),
            product.getImageUrl()
        );
    }
}
