package com.example.physicalmusicstore.app.product.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.physicalmusicstore.app.category.entity.Category;
import com.example.physicalmusicstore.app.product.dto.ProductRequest;
import com.example.physicalmusicstore.app.product.dto.ProductsResponse;
import com.example.physicalmusicstore.app.product.entity.Product;
import com.example.physicalmusicstore.app.product.repository.ProductRepository;
import com.example.physicalmusicstore.exception.NotFoundException;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductsResponse getAll(int page, int size) {
        Page<Product> products = this.productRepository.findAll(PageRequest.of(page - 1, size));
        List<Product> updatedProducts = this.changeImageUrls(products.getContent());
        return new ProductsResponse(
            (long) products.getTotalElements(),
            updatedProducts
        );
    }

    public ProductsResponse getAllInCategory(Long id, int page, int size) {
        Page<Product> products = this.productRepository.findAllByCategoryId(id, PageRequest.of(page - 1, size));
        List<Product> updatedProducts = this.changeImageUrls(products.getContent());
        return new ProductsResponse(
            (long) products.getTotalElements(),
            updatedProducts
        );
    }

    public Product getById(Long id) throws NotFoundException {
        Product product = this.productRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Cannot find this product"));
        return this.changeImageUrls(List.of(product)).get(0);
    }

    public Product create(Product request) {
        Product product = this.productRepository.save(request);
        return this.changeImageUrls(List.of(product)).get(0);
    }

    public Product edit(Long id, ProductRequest request, Category category) {
        Product product = this.getById(id);

        product.setName(request.name());
        product.setArtist(request.artist());
        product.setPrice(request.price());
        product.setDescription(request.description());
        product.setStock(request.stock());
        product.setCategory(category);
        product.setImageUrl(request.imageUrl());
        
        product = this.productRepository.save(product);

        return this.changeImageUrls(List.of(product)).get(0);
    }

    @Transactional
    public Product delete(Long id) {
        Product product = this.getById(id);

        product = this.productRepository.save(product);

        return this.changeImageUrls(List.of(product)).get(0);
    }

    private List<Product> changeImageUrls(List<Product> products) {
        return products.stream().map(product -> {
            product.setImageUrl("/uploads/products/" + product.getImageUrl().trim());
            return product;
        }).toList();
    }
}
