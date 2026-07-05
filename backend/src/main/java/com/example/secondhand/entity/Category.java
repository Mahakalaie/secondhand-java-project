package com.example.secondhand.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "category_status", nullable = false)
    private CategoryStatus categoryStatus;

    public Category(String name) {
        this.name = name;
        categoryStatus = CategoryStatus.ACTIVE;
    }

    public Category() {}

    @PrePersist
    private void prePersist() {
        if(categoryStatus == null)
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
