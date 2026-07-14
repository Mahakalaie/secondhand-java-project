package com.example.secondhand.controller;

import com.example.secondhand.dto.auth.LoginRequest;
import com.example.secondhand.dto.auth.LoginResponse;
import com.example.secondhand.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}