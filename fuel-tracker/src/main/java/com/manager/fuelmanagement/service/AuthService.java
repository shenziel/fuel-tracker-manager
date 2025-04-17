package com.manager.fuelmanagement.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.manager.fuelmanagement.model.BlacklistedToken;
import com.manager.fuelmanagement.model.User;
import com.manager.fuelmanagement.repository.BlacklistedTokenRepository;
import com.manager.fuelmanagement.repository.UserRepository;
import com.manager.fuelmanagement.security.JwtUtil;

import java.util.Date;
import java.util.Optional;

@Service
public class AuthService {
    private UserRepository userRepository;
    private JwtUtil jwtUtil;
    private final BlacklistedTokenRepository blacklistedTokenRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public AuthService(BlacklistedTokenRepository blacklistedTokenRepository, JwtUtil jwtUtil, UserRepository userRepository) {
        this.blacklistedTokenRepository = blacklistedTokenRepository;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    public String register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalStateException("Username already exists. Please choose a different one.");
        }
        userRepository.save(user);
        return "User registered successfully";
    }

    public String login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && passwordEncoder.matches(password, userOpt.get().getPassword())) {
            return jwtUtil.generateToken(username);
        }
        return null;
    }
    
    public void logout(String token) {
        Date expiryDate = jwtUtil.extractExpiration(token);
        blacklistedTokenRepository.save(new BlacklistedToken(token, expiryDate));
        System.out.println("🔒 Token blacklisted: " + token);
    }
}
