package com.example.demo.security.controller;

import com.example.demo.security.dto.AuthResponse;
import com.example.demo.security.dto.LoginRequest;
import com.example.demo.security.dto.RegisterRequest;
import com.example.demo.security.service.AuthService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/security/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Register API

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
        @Valid @RequestBody RegisterRequest request) {

        AuthResponse response =
            authService.register(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    // Login API

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
        @Valid @RequestBody LoginRequest request) {

        AuthResponse response =
            authService.login(request);

        return ResponseEntity.ok(response);
    }
}
