package com.example.demo.bean.scope.singleton.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("singleton")
public class UserService {

    public UserService() {
        System.out.println("UserService Object Created");
    }

    public void getUser() {
        System.out.println("Fetching user...");
    }
}
