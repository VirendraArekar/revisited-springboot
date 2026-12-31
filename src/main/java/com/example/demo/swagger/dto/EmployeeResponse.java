package com.example.demo.swagger.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Employee API response")
public class EmployeeResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "Virendra Arekar")
    private String name;

    @Schema(example = "virendra@gmail.com")
    private String email;

    @Schema(example = "IT")
    private String department;

    @Schema(example = "75000")
    private Double salary;

    public EmployeeResponse(Long id, String name, String email,
                            String department, Double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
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

    public String getDepartment() {
        return department;
    }

    public Double getSalary() {
        return salary;
    }
}
