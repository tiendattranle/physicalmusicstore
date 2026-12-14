package com.example.physicalmusicstore.app.category.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.physicalmusicstore.app.category.entity.Category;
import com.example.physicalmusicstore.app.category.facade.CategoryFacade;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryFacade categoryFacade;

    public CategoryController(CategoryFacade categoryFacade) {
        this.categoryFacade = categoryFacade;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Category> getAllCategories() {
        return this.categoryFacade.getAll();
    }

    @GetMapping(
        path = "{category}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Long getIdByCategoryName(@PathVariable String category) {
        return this.categoryFacade.getIdByCategoryName(category);
    }
}