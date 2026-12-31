package com.example.demo.security.controller;

import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

@RestController("securityUserController")
@RequestMapping("/api/security")
public class UserController {

    // Any authenticated user

    @GetMapping("/user/profile")
    public Map<String, Object> userProfile(
        Authentication authentication) {

        return Map.of(
            "message", "Welcome to your profile",
            "email", authentication.getName(),
            "role", authentication.getAuthorities()
        );
    }

    // ADMIN only

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, String> adminDashboard() {

        return Map.of(
            "message", "Welcome Admin",
            "access", "ADMIN"
        );
    }

    // MANAGER and ADMIN

    @GetMapping("/manager/reports")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public Map<String, String> managerReports() {

        return Map.of(
            "message", "Welcome Manager",
            "access", "MANAGER"
        );
    }

    // USER only

    @GetMapping("/user/dashboard")
    @PreAuthorize("hasRole('USER')")
    public Map<String, String> userDashboard() {

        return Map.of(
            "message", "Welcome User",
            "access", "USER"
        );
    }
}
