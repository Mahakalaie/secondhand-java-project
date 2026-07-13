package com.example.secondhand.controller;

import com.example.secondhand.dto.register.RegisterRequest;
import com.example.secondhand.service.RegisterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class RegisterController {
    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterRequest request) {
        registerService.register(request);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "registration completed successfully");
        response.put("status", 201);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
