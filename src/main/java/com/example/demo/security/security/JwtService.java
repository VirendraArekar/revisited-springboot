package com.example.demo.security.security;

import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final SecretKey secretKey;

    private final long expiration;

    public JwtService(
        @Value("${jwt.secret}") String secret,
        @Value("${jwt.expiration}") long expiration) {

        this.secretKey = Keys.hmacShaKeyFor(
            Decoders.BASE64.decode(secret)
        );

        this.expiration = expiration;
    }

    // Generate JWT token

    public String generateToken(UserDetails userDetails) {

        Date now = new Date();

        Date expiryDate = new Date(
            now.getTime() + expiration
        );

        return Jwts.builder()
            .subject(userDetails.getUsername())
            .issuedAt(now)
            .expiration(expiryDate)
            .signWith(secretKey)
            .compact();
    }

    // Extract username from token

    public String extractUsername(String token) {

        return extractAllClaims(token).getSubject();
    }

    // Validate token

    public boolean isTokenValid(
        String token,
        UserDetails userDetails) {

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
            && !isTokenExpired(token);
    }

    // Check expiration

    private boolean isTokenExpired(String token) {

        return extractAllClaims(token)
            .getExpiration()
            .before(new Date());
    }

    // Extract claims

    private Claims extractAllClaims(String token) {

        return Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    public long getExpiration() {
        return expiration;
    }
}
