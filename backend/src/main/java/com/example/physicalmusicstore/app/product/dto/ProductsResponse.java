package com.example.physicalmusicstore.app.product.dto;

import java.util.List;

import com.example.physicalmusicstore.app.product.entity.Product;

public record ProductsResponse (
    Long totalRecords,
    List<Product> products
) {}
