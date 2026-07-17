package com.example.secondhand.controller;

import com.example.secondhand.dto.rating.SellerRatingRequest;
import com.example.secondhand.dto.rating.SellerRatingResponse;
import com.example.secondhand.dto.rating.SellerRatingSummaryResponse;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.JwtService;
import com.example.secondhand.service.SellerRatingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seller-ratings")
public class SellerRatingController {

    private final SellerRatingService sellerRatingService;
    private final JwtService jwtService;

    public SellerRatingController(SellerRatingService sellerRatingService, JwtService jwtService) {
        this.sellerRatingService = sellerRatingService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<SellerRatingResponse> createRating(@Valid @RequestBody SellerRatingRequest request, @RequestHeader("Authorization") String authHeader) {

        Integer buyerId = getUserIdFromToken(authHeader);

        SellerRatingResponse response = sellerRatingService.createRating(request, buyerId);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/sellers/{sellerId}")
    public List<SellerRatingResponse> getSellerRatings(@PathVariable Integer sellerId) {

        return sellerRatingService.getSellerRatings(sellerId);
    }

    @GetMapping("/sellers/{sellerId}/summary")
    public SellerRatingSummaryResponse getSellerRatingSummary(@PathVariable Integer sellerId) {

        return sellerRatingService.getSellerRatingSummary(sellerId);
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
