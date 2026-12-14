package com.example.physicalmusicstore.app.category.facade;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.category.entity.Category;
import com.example.physicalmusicstore.app.category.service.CategoryService;

@Service
public class CategoryFacade {

    private final CategoryService categoryService;

    public CategoryFacade(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public List<Category> getAll() {
        return this.categoryService.getAll();
    }

    public Long getIdByCategoryName(String name) {
        return this.categoryService.getIdByCategoryName(name);
    }

    public Category getOne(Long id) {
        return this.categoryService.getById(id);
    }
}
