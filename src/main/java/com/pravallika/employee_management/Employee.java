package com.pravallika.employee_management;

import jakarta.persistence.*;

@Entity
@Table(name="employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name, email;

    public Employee(){

    }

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
