package com.example.secondhand.dto.admin;

public class AdminCategoryResponse {

    private Integer id;
    private String name;
    private String status;

    public AdminCategoryResponse() {
    }

    public AdminCategoryResponse(Integer id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}