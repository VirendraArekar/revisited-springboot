package com.example.demo.bean.lifecycle.repository;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    public EmployeeRepository() {
        System.out.println("1. EmployeeRepository constructor");
    }

    public void save() {
        System.out.println("Saving employee into database...");
    }
}