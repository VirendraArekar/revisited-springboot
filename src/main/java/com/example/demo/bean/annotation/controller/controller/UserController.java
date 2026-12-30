package com.example.demo.bean.annotation.controller.controller;

import com.example.demo.bean.annotation.controller.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user")
    public UserService getUser() {
        return new UserService(1, "Virendra");
    }
}
