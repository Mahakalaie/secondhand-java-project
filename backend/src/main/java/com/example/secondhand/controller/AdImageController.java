package com.example.secondhand.controller;

import com.example.secondhand.dto.adImage.AdImageRequest;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.AdImageService;
import com.example.secondhand.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ad_images")
public class AdImageController {

    private final AdImageService adImageService;
    private final JwtService jwtService;

    public AdImageController(AdImageService adImageService, JwtService jwtService) {
        this.adImageService = adImageService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> add(
            @Valid @RequestBody AdImageRequest request,
            @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);
        adImageService.add(request, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Image added successfully");
        response.put("status", 201);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{advertisementId}")
    public ResponseEntity<Map<String, Object>> deleteAll(
            @PathVariable Integer advertisementId,
            @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);
        adImageService.deleteAll(advertisementId, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Images deleted successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
