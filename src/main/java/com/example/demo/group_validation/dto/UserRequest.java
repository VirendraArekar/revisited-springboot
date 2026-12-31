package com.example.demo.group_validation.dto;

import com.example.demo.group_validation.group.CreateGroup;
import com.example.demo.group_validation.group.UpdateGroup;
import jakarta.validation.constraints.*;

public class UserRequest {

    // Required during CREATE and UPDATE
    @NotBlank(
        message = "Name is required",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    @Size(
        min = 3,
        max = 50,
        message = "Name must be between 3 and 50 characters",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    private String name;


    // Required only during CREATE
    @NotBlank(
        message = "Email is required",
        groups = CreateGroup.class
    )
    @Email(
        message = "Invalid email address",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    private String email;


    // Required only during CREATE
    @NotBlank(
        message = "Password is required",
        groups = CreateGroup.class
    )
    @Size(
        min = 8,
        message = "Password must contain at least 8 characters",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    private String password;


    // Required during CREATE and UPDATE
    @NotBlank(
        message = "Mobile number is required",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Invalid Indian mobile number",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    private String mobile;


    // Required only during CREATE
    @NotNull(
        message = "Age is required",
        groups = CreateGroup.class
    )
    @Min(
        value = 18,
        message = "Age must be at least 18",
        groups = {CreateGroup.class, UpdateGroup.class}
    )
    private Integer age;


    // Getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
