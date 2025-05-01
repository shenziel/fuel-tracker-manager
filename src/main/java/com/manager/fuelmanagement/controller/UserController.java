package com.manager.fuelmanagement.controller;

import java.util.Map;

import com.manager.fuelmanagement.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manager.fuelmanagement.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class UserController {
	private final UserService userService;

	@Autowired
	public UserController(UserService service) {
		userService = service;
	}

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
			User user = userService.registerUser(username, password);
			return Map.of("message", "User " + user.getUsername() + " registered successfully!");
		} catch (RuntimeException e) {
			return Map.of("error", e.getMessage());
		}
	}
}
