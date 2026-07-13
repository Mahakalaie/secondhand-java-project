package com.example.secondhand.dto.register;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "name can't be empty")
    @Size(min = 2, max = 100, message = "name must be between 2 and 100 characters")
    private String fullName;

    @NotBlank(message = "username can't be empty")
    @Size(min = 2, max = 100, message = "username must be between 2 and 100 characters")
    private String userName;

    @NotBlank(message = "password can't be empty")
    @Size(min = 8, max = 100, message = "password must be between 8 and 100 characters")
    private String password;

    @NotBlank(message = "phone number can't be empty")
    @Pattern(regexp = "^09\\d{9}$", message = "phone number must be exactly 11 digits and start with 09")
    private String phoneNumber;

    @NotBlank(message = "email can't be empty")
    @Email(message = "email format must be valid")
    @Size(max = 320, message = "email must be at most 320 characters")
    private String email;

    public RegisterRequest() {
    }

    public RegisterRequest(String fullName, String userName, String password, String phoneNumber, String email) {
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}