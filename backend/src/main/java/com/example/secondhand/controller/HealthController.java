package com.example.secondhand.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping
    public String checkHealth() {
        return "Backend is running";
    }

    @GetMapping("/database")
    public ResponseEntity<Map<String, Object>> checkDatabase() {
        Map<String, Object> responseBody = new HashMap<>();

        try {
            Connection connection = dataSource.getConnection();
            connection.close();

            responseBody.put("message", "Database is running");
            responseBody.put("database", true);
            responseBody.put("status", 200);

            return new ResponseEntity<>(responseBody, HttpStatus.OK);

        } catch (Exception e) {
            responseBody.put("message", "Database is not available. Please check Docker/PostgreSQL.");
            responseBody.put("database", false);
            responseBody.put("status", 503);

            return new ResponseEntity<>(responseBody, HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}