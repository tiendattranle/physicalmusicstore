package com.example.physicalmusicstore.app.product.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.physicalmusicstore.app.product.dto.ProductResponse;
import com.example.physicalmusicstore.app.product.dto.ProductsResponse;
import com.example.physicalmusicstore.app.product.facade.ProductFacace;

import jakarta.validation.constraints.Min;

@RestController 
@RequestMapping("/api")
public class ProductController {
    
    private final ProductFacace productFacace;

    public ProductController(ProductFacace productFacace) {
        this.productFacace = productFacace;
    }

    @GetMapping(
        path = "/products",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ProductsResponse getAllProducts(
        @RequestParam(defaultValue = "1") @Min(1) int page, 
        @RequestParam(defaultValue = "4") @Min(1) int size 
    ) {
        return this.productFacace.getAll(page, size);
    }

    @GetMapping(
        path = "/products/{category}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ProductsResponse getAllProductsInCategory(
        @PathVariable String category,
        @RequestParam(defaultValue = "1") @Min(1) int page, 
        @RequestParam(defaultValue = "4") @Min(1) int size 
    ) {
        return this.productFacace.getAllInCategory(category, page, size);
    }

    @GetMapping(
        path = "/product/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ProductResponse getProductById(@PathVariable @Min(1) Long id) {
        return this.productFacace.getById(id);
    }
}
