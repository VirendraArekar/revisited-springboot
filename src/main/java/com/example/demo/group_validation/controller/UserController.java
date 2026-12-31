package com.example.demo.group_validation.controller;

import com.example.demo.group_validation.dto.UserRequest;
import com.example.demo.group_validation.group.CreateGroup;
import com.example.demo.group_validation.group.UpdateGroup;
import com.example.demo.group_validation.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.*;

@RestController("customValidationUserController")
@RequestMapping("/api/group-validation/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    // CREATE USER
    @PostMapping
    public ResponseEntity<String> createUser(
        @Validated(CreateGroup.class)
        @RequestBody UserRequest request) {

        userService.createUser(request);

        return ResponseEntity.ok(
            "User created successfully"
        );
    }


    // UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(
        @PathVariable Long id,

        @Validated(UpdateGroup.class)
        @RequestBody UserRequest request) {

        userService.updateUser(id, request);

        return ResponseEntity.ok(
            "User updated successfully"
        );
    }
}
