package com.example.secondhandfx.dto;

public class LoginResponse {

    private String token;
    private Integer userId;
    private String username;
    private String role;

    public LoginResponse() {
    }

    public String getToken() {
        return token;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}