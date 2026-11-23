package com.pravallika.employee_management.repository;

import com.pravallika.employee_management.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
