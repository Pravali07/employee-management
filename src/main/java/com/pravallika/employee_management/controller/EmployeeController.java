package com.pravallika.employee_management.controller;

import com.pravallika.employee_management.Employee;
import com.pravallika.employee_management.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {
    public final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> show(){
        return employeeService.getEmployees();
    }

    @PostMapping("/employees")
    public Employee create(@RequestBody Employee employee){
       return employeeService.createEmployee(employee);
    }

    @GetMapping("/employees/{id}")
    public Employee getByEmployee(@PathVariable Long id){
        return employeeService.getByEmployee(id);
    }

    @PutMapping("/employees/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/employees/{id}")
    public void deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
    }
}
