package com.example.demo.swagger.controller;

import java.util.List;

import com.example.demo.swagger.dto.EmployeeRequest;
import com.example.demo.swagger.dto.EmployeeResponse;
import com.example.demo.swagger.service.EmployeeService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController("swaggerEmployeeController")
@RequestMapping("/api/swagger/employees")
@Tag(
    name = "Employee Management",
    description = "APIs for managing employees"
)
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE EMPLOYEE

    @PostMapping
    @Operation(
        summary = "Create employee",
        description = "Creates a new employee"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201",
            description = "Employee created successfully"),
        @ApiResponse(responseCode = "400",
            description = "Invalid request data")
    })
    public ResponseEntity<EmployeeResponse> createEmployee(
        @Valid @RequestBody EmployeeRequest request) {

        EmployeeResponse response =
            employeeService.createEmployee(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    // GET ALL EMPLOYEES

    @GetMapping
    @Operation(
        summary = "Get all employees",
        description = "Returns all employees"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Employees retrieved successfully"
    )
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {

        return ResponseEntity.ok(
            employeeService.getAllEmployees()
        );
    }

    // GET EMPLOYEE BY ID

    @GetMapping("/{id}")
    @Operation(
        summary = "Get employee by ID",
        description = "Fetches an employee using employee ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200",
            description = "Employee found"),
        @ApiResponse(responseCode = "404",
            description = "Employee not found")
    })
    public ResponseEntity<EmployeeResponse> getEmployeeById(

        @Parameter(
            description = "Employee ID",
            example = "1",
            required = true
        )
        @PathVariable Long id) {

        return ResponseEntity.ok(
            employeeService.getEmployeeById(id)
        );
    }

    // UPDATE EMPLOYEE

    @PutMapping("/{id}")
    @Operation(
        summary = "Update employee",
        description = "Updates an existing employee"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200",
            description = "Employee updated successfully"),
        @ApiResponse(responseCode = "404",
            description = "Employee not found"),
        @ApiResponse(responseCode = "400",
            description = "Invalid request")
    })
    public ResponseEntity<EmployeeResponse> updateEmployee(

        @PathVariable Long id,

        @Valid @RequestBody EmployeeRequest request) {

        return ResponseEntity.ok(
            employeeService.updateEmployee(id, request)
        );
    }

    // DELETE EMPLOYEE

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete employee",
        description = "Deletes an employee using employee ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204",
            description = "Employee deleted successfully"),
        @ApiResponse(responseCode = "404",
            description = "Employee not found")
    })
    public ResponseEntity<Void> deleteEmployee(
        @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
}
