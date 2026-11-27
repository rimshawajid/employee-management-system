package com.rimsha.employee.service;
import com.rimsha.employee.entity.Employee;
import com.rimsha.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService {
 private final EmployeeRepository repo;
 public EmployeeService(EmployeeRepository repo){this.repo=repo;}
 public Employee create(Employee e){if(repo.existsByEmail(e.getEmail())) throw new IllegalArgumentException("Email already exists"); return repo.save(e);}
 public List<Employee> all(){return repo.findAll();}
 public Employee get(Long id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Employee not found: "+id));}
 public Employee update(Long id, Employee input){Employee e=get(id); e.setName(input.getName()); e.setEmail(input.getEmail()); e.setDepartment(input.getDepartment()); e.setSalary(input.getSalary()); return repo.save(e);}
 public void delete(Long id){repo.delete(get(id));}
}