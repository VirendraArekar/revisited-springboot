package com.example.demo.aop.custom.controller;

import com.example.demo.aop.custom.model.Employee;
import com.example.demo.aop.custom.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/custom-aop/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(
        EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    @GetMapping("/{id}")
    public Employee getEmployee(
        @PathVariable Long id) {

        return employeeService.getEmployee(id);
    }

    @PostMapping
    public String createEmployee(
        @RequestBody Employee employee) {

        return employeeService.createEmployee(employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(
        @PathVariable Long id) {

        return employeeService.deleteEmployee(id);
    }

    @GetMapping("/department")
    public String getDepartment() {

        return employeeService.getDepartment();
    }
}

