package com.example.demo.aop.custom.service;

import com.example.demo.aop.custom.annotation.LogExecution;
import com.example.demo.aop.custom.model.Employee;
import org.springframework.stereotype.Service;

@Service("customAopEmployeeService")
public class EmployeeService {

    @LogExecution("Get employee details")
    public Employee getEmployee(Long id) {

        return new Employee(
            id,
            "Virendra",
            "IT",
            1600000
        );
    }

    @LogExecution("Create new employee")
    public String createEmployee(Employee employee) {

        return "Employee created successfully: "
            + employee.getName();
    }

    @LogExecution("Delete employee")
    public String deleteEmployee(Long id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid employee ID"
            );
        }

        return "Employee deleted successfully: " + id;
    }

    // No annotation: AOP will not intercept this method
    public String getDepartment() {

        return "IT Department";
    }
}
