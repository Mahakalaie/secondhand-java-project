package com.example.secondhand.controller;

import com.example.secondhand.dto.admin.AdminCategoryRequest;
import com.example.secondhand.dto.admin.AdminCategoryResponse;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.AdminCategoryService;
import com.example.secondhand.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/categories")
public class AdminCategoryController {

    private final AdminCategoryService adminCategoryService;
    private final JwtService jwtService;

    public AdminCategoryController(AdminCategoryService adminCategoryService, JwtService jwtService) {
        this.adminCategoryService = adminCategoryService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public List<AdminCategoryResponse> getAllCategories(@RequestHeader("Authorization") String authHeader) {

        Integer adminId = getUserIdFromToken(authHeader);

        return adminCategoryService.getAllCategories(adminId);
    }

    @PostMapping
    public ResponseEntity<AdminCategoryResponse> createCategory(@Valid @RequestBody AdminCategoryRequest request, @RequestHeader("Authorization") String authHeader) {

        Integer adminId = getUserIdFromToken(authHeader);

        AdminCategoryResponse response = adminCategoryService.createCategory(request, adminId);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCategory(@PathVariable Integer id, @Valid @RequestBody AdminCategoryRequest request, @RequestHeader("Authorization") String authHeader) {

        Integer adminId = getUserIdFromToken(authHeader);

        adminCategoryService.updateCategory(id, request, adminId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Category updated successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCategory(@PathVariable Integer id, @RequestHeader("Authorization") String authHeader) {

        Integer adminId = getUserIdFromToken(authHeader);

        adminCategoryService.deleteCategory(id, adminId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Category deleted successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private Integer getUserIdFromToken(String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);

        return userId;
    }
}