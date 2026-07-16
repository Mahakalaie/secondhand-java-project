package com.example.secondhand.dto.admin;

import jakarta.validation.constraints.NotBlank;

public class AdminCategoryRequest {

    @NotBlank(message = "Category name can't be empty")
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