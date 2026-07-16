package com.example.secondhand.controller;

import com.example.secondhand.dto.admin.AdminReviewRequest;
import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.AdminAdvertisementService;
import com.example.secondhand.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/advertisements")
public class AdminAdvertisementController {

    private final AdminAdvertisementService adminAdvertisementService;
    private final JwtService jwtService;

    public AdminAdvertisementController(AdminAdvertisementService adminAdvertisementService, JwtService jwtService) {
        this.adminAdvertisementService = adminAdvertisementService;
        this.jwtService = jwtService;
    }

    @GetMapping("/pending")
    public List<AdvertisementListResponse> getPendingAdvertisements(@RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        return adminAdvertisementService.getPendingAdvertisements(adminId);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<Map<String, Object>> approveAdvertisement(@PathVariable Integer id, @RequestBody(required = false) AdminReviewRequest request, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        String note = null;

        if (request != null) {
            note = request.getNote();
        }

        adminAdvertisementService.approveAdvertisement(id, adminId, note);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement approved successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<Map<String, Object>> rejectAdvertisement(@PathVariable Integer id, @RequestBody(required = false) AdminReviewRequest request, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        String note = null;

        if (request != null) {
            note = request.getNote();
        }

        adminAdvertisementService.rejectAdvertisement(id, adminId, note);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement rejected successfully");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAdvertisement(@PathVariable Integer id, @RequestBody(required = false) AdminReviewRequest request, @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer adminId = jwtService.getUserId(token);

        String note = null;

        if (request != null) {
            note = request.getNote();
        }

        adminAdvertisementService.deleteAdvertisement(id, adminId, note);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Advertisement deleted successfully by admin");
        response.put("status", 200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}