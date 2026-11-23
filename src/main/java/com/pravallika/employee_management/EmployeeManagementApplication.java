package com.pravallika.employee_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        System.out.println("MYSQL_USER: " + System.getenv("MYSQL_USER"));
        System.out.println("MYSQL_PASSWORD present: " +
                (System.getenv("MYSQL_PASSWORD") != null));
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }

}
