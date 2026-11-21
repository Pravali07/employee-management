package com.pravallika.employee_management;

public class Employee {
    private Long id;
    private String name, email;
    public Employee(Long id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return this.email;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public Long getId(){
        return this.id;
    }
}
