package com.example.demo.validation.controller;

import com.example.demo.validation.dto.UserRequest;
import com.example.demo.validation.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController("validationUserController")
@RequestMapping("/api/validation/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> createUser(
        @Valid @RequestBody UserRequest request) {

        return ResponseEntity.ok(
            userService.createUser(request)
        );
    }
}
