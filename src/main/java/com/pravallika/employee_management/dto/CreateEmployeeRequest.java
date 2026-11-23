package com.pravallika.employee_management.dto;

public class CreateEmployeeRequest {
    private String email;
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
