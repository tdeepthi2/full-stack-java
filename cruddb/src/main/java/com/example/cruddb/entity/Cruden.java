package com.example.cruddb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Cruden {
    @Id
    @Min(value=3,message="roll number should be at least 3 digits")
    private int rollno;

    @NotBlank(message="name should not be empty")
    @Size(min=3,max=10,message="name should be between 3 to 10 characters")
    private String name;

    @NotBlank(message="department should not be empty")
    private String dept;

    private  double salary;

    @Min(value=2,message="id should be given a 2 digit")
    @Max(value=10,message="id should be less than 10 numbers")
    private int id;


    private String gender;
    private String password;
    
    public Cruden(String dept, String gender, int id, String name, int rollno, double salary, String password) {
        this.dept = dept;
        this.gender = gender;
        this.id = id;
        this.name = name;
        this.rollno = rollno;
        this.salary = salary;
        this.password=password;
    }

    public Cruden() {
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getPassword()
    {
        return password;
        }
    public void setPassword(String password){
        this.password=password;
    } 
    
    

}