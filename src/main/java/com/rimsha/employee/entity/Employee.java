package com.rimsha.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="employees")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false) private String name;
 @NotBlank @Email @Column(nullable=false, unique=true) private String email;
 @NotBlank @Column(nullable=false) private String department;
 @PositiveOrZero private double salary;
 public Employee() {}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public double getSalary(){return salary;} public void setSalary(double v){salary=v;}
}