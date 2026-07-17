package com.example.secondhand.controller;

import com.example.secondhand.dto.category.CategoryResponse;
import com.example.secondhand.entity.Category;
import com.example.secondhand.entity.CategoryStatus;
import com.example.secondhand.repository.CategoryRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<CategoryResponse> getActiveCategories() {

        List<Category> categories = categoryRepository.findAllByCategoryStatus(CategoryStatus.ACTIVE);

        List<CategoryResponse> responses = new ArrayList<>();

        for (Category category : categories) {
            CategoryResponse response = new CategoryResponse(category.getId(), category.getName());
            responses.add(response);
        }

        return responses;
    }
}