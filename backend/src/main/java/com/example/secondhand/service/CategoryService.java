package com.example.secondhand.service;

import com.example.secondhand.dto.category.CategoryResponse;
import com.example.secondhand.entity.Category;
import com.example.secondhand.entity.CategoryStatus;
import com.example.secondhand.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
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
