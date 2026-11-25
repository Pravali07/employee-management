
package com.pravallika.employee_management.controller;

import com.pravallika.employee_management.dto.CreateEmployeeRequest;
import com.pravallika.employee_management.dto.EmployeeResponse;
import com.pravallika.employee_management.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Get all employees
    @GetMapping("/employees")
    public List<EmployeeResponse> show() {
        return employeeService.getEmployees();
    }

    // Create employee
    @PostMapping("/employees")
    public EmployeeResponse create(
           @Valid @RequestBody CreateEmployeeRequest request
    ) {
        return employeeService.createEmployee(request);
    }

    // Get employee by ID
    @GetMapping("/employees/{id}")
    public EmployeeResponse getByEmployee(@PathVariable Long id) {
        return employeeService.getByEmployee(id);
    }

    // Update employee
    @PutMapping("/employees/{id}")
    public EmployeeResponse updateEmployee(
            @PathVariable Long id,
            @RequestBody CreateEmployeeRequest request
    ) {
        return employeeService.updateEmployee(id, request);
    }

    // Delete employee
    @DeleteMapping("/employees/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
}
