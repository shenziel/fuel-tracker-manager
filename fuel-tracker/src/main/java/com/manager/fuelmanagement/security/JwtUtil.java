package com.manager.fuelmanagement.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    @Value("${JWT_SECRET}")
    private String secret;
    
    private final SecretKey key = Keys.hmacShaKeyFor("j9RhNsLHUGcDArVgU1JNbkpTWW4vFaQ39KhSV/osdAk=".getBytes());


    public String extractUsername(String token) {
        return parseClaims(token).getPayload().getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        return extractUsername(token).equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return parseClaims(token).getPayload().getExpiration().before(new Date());
    }

    private Jws<Claims> parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);
    }

    public String generateToken(String username) {
        return Jwts.builder()
                .claim("sub", username) // 👈 Replace .setSubject() with .claim("sub", username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiry
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }
    
    public Claims extractClaims(String token) {
        return Jwts.parser() // ✅ Use Jwts.parser() instead of Jwts.parserBuilder()
                .verifyWith(key) // ✅ Use verifyWith() instead of setSigningKey()
                .build()
                .parseSignedClaims(token) // ✅ Use parseSignedClaims() instead of parseClaimsJws()
                .getPayload();
    }

    public boolean validateToken(String token, String username) {
        return username.equals(extractUsername(token)) && !isTokenExpired(token);
    }
}