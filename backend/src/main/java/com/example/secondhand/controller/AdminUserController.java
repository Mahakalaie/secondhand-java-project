package com.example.secondhand.controller;

import com.example.secondhand.dto.admin.AdminUserResponse;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.AdminUserService;
import com.example.secondhand.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final JwtService jwtService;

    public AdminUserController(AdminUserService adminUserService, JwtService jwtService) {
        this.adminUserService = adminUserService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public List<AdminUserResponse> getAllUsers(@RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        return adminUserService.getAllUsers(adminId);
    }

    @PutMapping("/{id}/block")
    public ResponseEntity<Map<String, Object>> blockUser(@PathVariable Integer id, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        adminUserService.blockUser(id, adminId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User blocked successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<Map<String, Object>> activateUser(@PathVariable Integer id, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        adminUserService.activateUser(id, adminId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User activated successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}