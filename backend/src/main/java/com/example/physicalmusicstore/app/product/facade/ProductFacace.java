package com.example.physicalmusicstore.app.product.facade;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.category.entity.Category;
import com.example.physicalmusicstore.app.category.service.CategoryService;
import com.example.physicalmusicstore.app.product.dto.ProductRequest;
import com.example.physicalmusicstore.app.product.dto.ProductResponse;
import com.example.physicalmusicstore.app.product.dto.ProductsResponse;
import com.example.physicalmusicstore.app.product.entity.Product;
import com.example.physicalmusicstore.app.product.service.ProductService;

@Service
public class ProductFacace {

    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductFacace(
        ProductService productService,
        CategoryService categoryService
    ) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    public ProductsResponse getAll(int page, int size) {
        return this.productService.getAll(page, size);
    }

    public ProductsResponse getAllInCategory(String category, int page, int size) {
        Long id = this.categoryService.getIdByCategoryName(category);
        return this.productService.getAllInCategory(id, page, size);
    }

    public ProductResponse getById(Long id) {
        Product product = this.productService.getById(id);
        return new ProductResponse(product);
    }
    
    public Product edit(ProductRequest request) {
        Category category = this.categoryService.getById(request.categoryId());

        return this.productService.edit(request.id(), request, category);
    }
}
