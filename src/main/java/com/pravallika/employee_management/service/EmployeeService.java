package com.pravallika.employee_management.service;

import com.pravallika.employee_management.Employee;
import com.pravallika.employee_management.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }
    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

    public Employee createEmployee(Employee employee){
       return employeeRepository.save(employee);
    }

    public Employee getByEmployee(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"
                ));
    }

    public Employee updateEmployee(Long id, Employee employee){
        Employee emp = this.getByEmployee(id);
        emp.setEmail(employee.getEmail());
        emp.setName(employee.getName());

        return employeeRepository.save(emp);
    }

    public void deleteEmployee(Long id){
        Employee emp = this.getByEmployee(id);
        employeeRepository.delete(emp);
    }
}
