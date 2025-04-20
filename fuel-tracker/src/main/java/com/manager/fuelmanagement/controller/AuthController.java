package com.manager.fuelmanagement.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manager.fuelmanagement.model.User;
import com.manager.fuelmanagement.security.TokenBlacklistService;
import com.manager.fuelmanagement.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {
	private final AuthService authService;
	private final AuthService logoutService;

	public AuthController(AuthService authService, TokenBlacklistService tokenBlacklistService,
			AuthService logoutService) {
		this.authService = authService;
		this.logoutService = logoutService;
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody User user) {
		String message = authService.register(user);
		return ResponseEntity.ok(Map.of("message", message));
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
		System.out.println(request.get("username"));
		String token = authService.login(request.get("username"), request.get("password"));
		if (token != null) {
			return ResponseEntity.ok(Map.of("token", token));
		}
		return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
	}

	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpServletRequest request) {
		String authHeader = request.getHeader("Authorization");

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			logoutService.logout(token); // ✅ Add token to blacklist
			return ResponseEntity.ok("Logged out successfully");
		}

		return ResponseEntity.badRequest().body("No token found in request");
	}
}
