package com.example.service;

import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;
import java.util.List;


@Service
public class EmployeeService {
	
	private EmployeeRepository repository;
	
	public EmployeeService(EmployeeRepository repository) {
	    this.repository = repository;
	}
	
	public Employee createEmployee(Employee emplyoee) {
		if(repository.existsByEmail(emplyoee.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		if(repository.existsByPhone(emplyoee.getPhone())) {
			throw new RuntimeException("Phone number already exits");
		}
		
		return repository.save(emplyoee);
	}
	
	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found"));
	}
	
	
	public List<Employee> getAllEmployees(){
		return repository.findAll();
	}
	
	
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existingEmployee = repository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found"));
		
		
		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setPhone(employee.getPhone());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setSalary(employee.getSalary());
		
		return repository.save(existingEmployee);
	}
	
	public void deleteEmployee(Long id) {
		if(repository.existsById(id)) {
			repository.deleteById(id);
		} else {
			throw new RuntimeException("Employee not found");
		}
	}
	
	
	
/**
 * EmployeeService access to EmployeeRepository	
 */
/**
 * EmployeeController
        ↓
   EmployeeService
        ↓
 EmployeeRepository
        ↓
    PostgreSQL
 */
	
	
}
