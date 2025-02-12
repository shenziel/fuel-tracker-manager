package com.manager.fuelmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.manager.fuelmanagement.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String username, @RequestParam String password) {
        if (userService.authenticate(username, password)) {
            return Map.of("message", "Login successful!");
        }
        return Map.of("error", "Invalid username or password");
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestParam String username, @RequestParam String password) {
        try {
            userService.registerUser(username, password);
            return Map.of("message", "User registered successfully!");
        } catch (RuntimeException e) {
            return Map.of("error", e.getMessage());
        }
    }
}
