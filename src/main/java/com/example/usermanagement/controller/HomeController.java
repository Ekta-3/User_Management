package com.example.usermanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User Management API");
        response.put("version", "1.0");
        response.put("endpoints", Map.of(
            "GET /api/users", "Get all users",
            "POST /api/users", "Create a new user",
            "DELETE /api/users/{id}", "Delete a user by ID",
            "GET /h2-console", "H2 Database Console"
        ));
        return ResponseEntity.ok(response);
    }

}
