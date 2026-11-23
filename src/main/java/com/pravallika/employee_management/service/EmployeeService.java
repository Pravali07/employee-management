
package com.pravallika.employee_management.service;

import com.pravallika.employee_management.Employee;
import com.pravallika.employee_management.dto.CreateEmployeeRequest;
import com.pravallika.employee_management.dto.EmployeeResponse;
import com.pravallika.employee_management.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Get all employees
    public List<EmployeeResponse> getEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(employee -> new EmployeeResponse(
                        employee.getId(),
                        employee.getName(),
                        employee.getEmail()
                ))
                .toList();
    }

    // Create employee
    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {

        Employee employee = new Employee(
                null,
                request.getName(),
                request.getEmail()
        );

        Employee savedEmployee = employeeRepository.save(employee);

        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getEmail()
        );
    }

    // Get employee by ID
    public EmployeeResponse getByEmployee(Long id) {

        Employee employee = getEmployeeEntity(id);

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail()
        );
    }

    // Update employee
    public EmployeeResponse updateEmployee(
            Long id,
            CreateEmployeeRequest request
    ) {
        Employee employee = getEmployeeEntity(id);

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());

        Employee updatedEmployee = employeeRepository.save(employee);

        return new EmployeeResponse(
                updatedEmployee.getId(),
                updatedEmployee.getName(),
                updatedEmployee.getEmail()
        );
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeEntity(id);
        employeeRepository.delete(employee);
    }

    // Internal helper method
    private Employee getEmployeeEntity(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found with id: " + id
                ));
    }
}
