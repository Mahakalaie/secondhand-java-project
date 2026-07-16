package com.example.secondhand.controller;

import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.dto.favorite.FavoriteRequest;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.FavoriteService;
import com.example.secondhand.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final JwtService jwtService;

    public FavoriteController(FavoriteService favoriteService, JwtService jwtService) {
        this.favoriteService = favoriteService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> addFavorite(
            @Valid @RequestBody FavoriteRequest request,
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

        favoriteService.addFavorite(request, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement successfully added to favorites");
        response.put("status", 201);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{advertisementId}")
    public ResponseEntity<Map<String, Object>> removeFavorite(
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

        favoriteService.removeFavorite(advertisementId, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement successfully removed from favorites");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public List<AdvertisementListResponse> getUserFavorites(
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

        return favoriteService.getUserFavorites(userId);
    }
}
