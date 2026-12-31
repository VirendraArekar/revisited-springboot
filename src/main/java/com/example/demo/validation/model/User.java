package com.example.demo.validation.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "app_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Integer age;
    private String mobile;
    private String passwordHash;

    @Embedded
    private Address address;

    protected User() {
    }

    public User(String name, String email,
                Integer age, String mobile, String passwordHash,
                Address address) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.mobile = mobile;
        this.passwordHash = passwordHash;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }

    public String getMobile() {
        return mobile;
    }

    @JsonIgnore
    public String getPasswordHash() {
        return passwordHash;
    }

    public Address getAddress() {
        return address;
    }
}
