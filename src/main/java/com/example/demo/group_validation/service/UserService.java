package com.example.demo.group_validation.service;

import com.example.demo.group_validation.dto.UserRequest;
import org.springframework.stereotype.Service;

@Service("groupValidationUserService")
public class UserService {

    public void createUser(UserRequest request) {

        System.out.println("Creating user: " + request.getName());

        // Save user in database
    }

    public void updateUser(Long id, UserRequest request) {

        System.out.println("Updating user ID: " + id);

        // Update existing user in database
    }
}
