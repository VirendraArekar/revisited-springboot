package com.example.demo.bean.annotation.repository.repository;

import org.springframework.stereotype.Repository;

@Repository("annotationEmployeeRepository")
public class EmployeeRepository {

    public String findEmployeeById(Long id) {
        return "Employee ID: " + id;
    }

    public void saveEmployee(String name) {
        System.out.println("Saving employee: " + name);
    }
}
