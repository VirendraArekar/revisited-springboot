package com.example.demo.bean.annotation.repository.service;

import com.example.demo.bean.annotation.repository.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service("annotationEmployeeService")
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public String getEmployee(Long id) {
        return repository.findEmployeeById(id);
    }
}
