package com.example.demo.swagger.service;

import java.util.*;

import com.example.demo.swagger.dto.EmployeeRequest;
import com.example.demo.swagger.dto.EmployeeResponse;
import com.example.demo.swagger.entity.Employee;
import com.example.demo.swagger.exception.EmployeeNotFoundException;
import org.springframework.stereotype.Service;

@Service("swaggerEmployeeService")
public class EmployeeService {

    private final Map<Long, Employee> employees = new HashMap<>();

    private Long idCounter = 1L;

    public EmployeeResponse createEmployee(EmployeeRequest request) {

        Employee employee = new Employee(
            idCounter++,
            request.getName(),
            request.getEmail(),
            request.getDepartment(),
            request.getSalary()
        );

        employees.put(employee.getId(), employee);

        return convertToResponse(employee);
    }

    public List<EmployeeResponse> getAllEmployees() {

        return employees.values()
            .stream()
            .map(this::convertToResponse)
            .toList();
    }

    public EmployeeResponse getEmployeeById(Long id) {

        Employee employee = employees.get(id);

        if (employee == null) {
            throw new EmployeeNotFoundException(
                "Employee not found with id: " + id
            );
        }

        return convertToResponse(employee);
    }

    public EmployeeResponse updateEmployee(
        Long id, EmployeeRequest request) {

        Employee employee = employees.get(id);

        if (employee == null) {
            throw new EmployeeNotFoundException(
                "Employee not found with id: " + id
            );
        }

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());

        return convertToResponse(employee);
    }

    public void deleteEmployee(Long id) {

        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException(
                "Employee not found with id: " + id
            );
        }

        employees.remove(id);
    }

    private EmployeeResponse convertToResponse(Employee employee) {

        return new EmployeeResponse(
            employee.getId(),
            employee.getName(),
            employee.getEmail(),
            employee.getDepartment(),
            employee.getSalary()
        );
    }
}
