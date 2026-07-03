package com.example.secondhand.entity;

public class Category {
    Integer id;
    String name;
    CategoryStatus categoryStatus;

    public Category(String name) {
        this.name = name;
        categoryStatus = CategoryStatus.ACTIVE;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CategoryStatus getCategoryStatus() {
        return categoryStatus;
    }

    public void setCategoryStatus(CategoryStatus categoryStatus) {
        this.categoryStatus = categoryStatus;
    }
}
