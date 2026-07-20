package com.example.secondhandfx.dto;

public class AdminUserResponse {

    private Integer id;
    private String fullName;
    private String username;
    private String phoneNumber;
    private String email;
    private String role;
    private String status;
    private String createdAt;

    public AdminUserResponse() {
    }

    public Integer getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
