package com.example.laworder.controller;

import com.example.laworder.entity.User;
import com.example.laworder.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            User authenticatedUser = authService.login(user.getEmail(), user.getPassword());
            if (authenticatedUser != null) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Login successful");
                response.put("user", authenticatedUser);
                response.put("userId", authenticatedUser.getId());
                response.put("username", authenticatedUser.getUsername());
                response.put("role", authenticatedUser.getRole());
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body("Invalid credentials");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Login failed: " + e.getMessage());
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            // Check if user exists using the service method
            if (authService.userExists(user.getEmail())) {
                return ResponseEntity.badRequest().body("User already exists with this email");
            }
            
            // Register the user using the service method
            User registeredUser = authService.register(user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Registration successful");
            response.put("user", registeredUser);
            response.put("userId", registeredUser.getId());
            response.put("username", registeredUser.getUsername());
            response.put("role", registeredUser.getRole());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }
    
    // Optional: Check if email exists
    @GetMapping("/check-email/{email}")
    public ResponseEntity<?> checkEmailExists(@PathVariable String email) {
        boolean exists = authService.userExists(email);
        Map<String, Boolean> response = new HashMap<>();
        response.put("exists", exists);
        return ResponseEntity.ok(response);
    }
}