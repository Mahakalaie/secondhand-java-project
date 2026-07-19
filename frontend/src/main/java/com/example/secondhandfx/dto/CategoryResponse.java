package com.example.secondhandfx.dto;

public class CategoryResponse {

    private Integer id;
    private String name;

    public CategoryResponse() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
