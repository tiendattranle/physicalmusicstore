package com.example.physicalmusicstore.app.category.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.category.entity.Category;
import com.example.physicalmusicstore.app.category.repository.CategoryRepository;
import com.example.physicalmusicstore.exception.NotFoundException;

@Service
public class CategoryService {
    
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAll() {
        return this.categoryRepository.findAll();
    }

    public Category getById(Long id) {
        return this.categoryRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Category not found"));
    }

    public Long getIdByCategoryName(String category) {
        return this.categoryRepository.findByName(category)
                    .orElseThrow(() -> new NotFoundException("Category ID not found"))
                    .getId();
    }
}
