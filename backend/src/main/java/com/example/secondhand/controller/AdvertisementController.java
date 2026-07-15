package com.example.secondhand.controller;

import com.example.secondhand.dto.advertisement.*;
import com.example.secondhand.entity.ItemCondition;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.AdvertisementService;
import com.example.secondhand.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/advertisements")
public class AdvertisementController {

    private final AdvertisementService advertisementService;
    private final JwtService jwtService;

    public AdvertisementController(AdvertisementService advertisementService, JwtService jwtService) {
        this.advertisementService = advertisementService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<AdvertisementCreatedResponse> createAdvertisement(@Valid @RequestBody AdvertisementCreateRequest request, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);
        AdvertisementCreatedResponse response = advertisementService.create(request, userId);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public List<AdvertisementListResponse> getActiveAdvertisements() {
        return advertisementService.getActiveAdvertisements();
    }

    @GetMapping("/search")
    public List<AdvertisementListResponse> searchAdvertisements(@RequestParam(required = false) String keyword, @RequestParam(required = false) Integer categoryId, @RequestParam(required = false) Integer cityId, @RequestParam(required = false) Long minPrice, @RequestParam(required = false) Long maxPrice, @RequestParam(required = false) ItemCondition itemCondition, @RequestParam(required = false) String sort) {
        return advertisementService.searchAdvertisements(keyword, categoryId, cityId, minPrice, maxPrice, itemCondition, sort);
    }

    @GetMapping("/{id}")
    public AdvertisementDetailsResponse getAdvertisementDetails(@PathVariable Integer id) {
        return advertisementService.getAdvertisementDetails(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAdvertisement(@PathVariable Integer id, @Valid @RequestBody AdvertisementUpdateRequest request, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);

        advertisementService.update(request, id, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement updated successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAdvertisement(@PathVariable Integer id, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);

        advertisementService.softDelete(id, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement was successfully deleted");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}/sold")
    public ResponseEntity<Map<String, Object>> markAdvertisementAsSold(@PathVariable Integer id, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);

        advertisementService.markAsSold(id, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement status updated to SOLD successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}