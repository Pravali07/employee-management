package com.pravallika.employee_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CreateEmployeeRequest {
    @Email(message = "Please enter email in correct format")
    private String email;
    @NotBlank(message = "Name is required")
    private String name;

    public CreateEmployeeRequest(){
    }

    public String getEmail(){
        return this.email;
    }

    public String getName(){
        return this.name;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setName(String name){
        this.name = name;
    }
}
