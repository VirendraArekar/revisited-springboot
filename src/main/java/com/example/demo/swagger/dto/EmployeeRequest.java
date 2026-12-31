package com.example.demo.swagger.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Employee creation and update request")
public class EmployeeRequest {

    @Schema(
        description = "Employee full name",
        example = "Virendra Arekar"
    )
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(
        description = "Employee email address",
        example = "virendra@gmail.com"
    )
    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    @Schema(
        description = "Employee department",
        example = "IT"
    )
    @NotBlank(message = "Department is required")
    private String department;

    @Schema(
        description = "Employee salary",
        example = "75000"
    )
    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    private Double salary;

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
