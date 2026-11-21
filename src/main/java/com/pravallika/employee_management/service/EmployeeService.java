package com.pravallika.employee_management.service;

import com.pravallika.employee_management.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<Employee>();
    public List<Employee> getEmployees(){
        return employees;
    }

    public Employee createEmployee(Employee employee){
        employees.add(employee);
        return employee;
    }

    public Employee getByEmployee(Long id){
        for (Employee employee : employees){
            if(Objects.equals(employee.getId(), id)){
                return employee;
            }
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Employee not found"
        );
    }

    public Employee updateEmployee(Long id, Employee employee){
        for(Employee emp: employees){
            if(Objects.equals(emp.getId(), id)){
                emp.setEmail(employee.getEmail());
                emp.setName(employee.getName());
                return emp;
            }
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Employee not found"
        );
    }

    public void deleteEmployee(Long id){
        employees.removeIf(emp -> Objects.equals(emp.getId(), id));
    }
}
