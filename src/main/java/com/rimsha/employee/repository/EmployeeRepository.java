package com.rimsha.employee.repository;
import com.rimsha.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepository extends JpaRepository<Employee,Long> { boolean existsByEmail(String email); }