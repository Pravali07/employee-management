package com.pravallika.employee_management.dto;

public class EmployeeResponse {
    private final Long id;
    private final String email;
    private final String name;

    public EmployeeResponse(Long id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }


    public String getEmail(){
        return this.email;
    }

    public String getName(){
        return this.name;
    }

    public Long getId()
    {
        return this.id;
    }
}
