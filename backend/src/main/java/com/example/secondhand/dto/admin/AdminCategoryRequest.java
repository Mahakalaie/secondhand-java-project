package com.example.secondhand.dto.admin;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AdminCategoryRequest {

    @NotBlank(message = "Category name can't be empty")
    @Size(max = 100, message = "Category name must be at most 100 characters")
    private String name;

    public AdminCategoryRequest() {
    }

    public AdminCategoryRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}