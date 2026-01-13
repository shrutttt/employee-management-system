package com.example.employee_management_system.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee_management_system.entity.Employee_entity;
import com.example.employee_management_system.exception.ResourceNotFoundException;
import com.example.employee_management_system.repository.Employee_repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class EmployeeService {
	
	@Autowired
	private Employee_repository repository;
	
	public Employee_entity save(Employee_entity employee)
	{
		return repository.save(employee);
	}
	
	
	public Employee_entity getById(Long id)
	{
		return repository.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Employee does not found with this id"+id));
		
	}
	
	
	public List<Employee_entity> getAllEmployee()
	{
		
		return repository.findAll();
	}
	
	
	public Employee_entity updateEmployee(Long id,Employee_entity employee)
	{
		Employee_entity existing =getById(id);
		
		existing.setName(employee.getName());
		existing.setEmail(employee.getEmail());
		existing.setSalary(employee.getSalary());
		return repository.save(existing) ;
		
	}
	
	public void delete_Employee(Long id)
	{
		Employee_entity employee=getById(id);
		repository.delete(employee);
		
	}
	
	public Page<Employee_entity> getEmployeesWithPaginationAndSorting(
	        int page,
	        int size,
	        String sortBy,
	        String direction
	) {
	    Sort sort = direction.equalsIgnoreCase("desc")
	            ? Sort.by(sortBy).descending()
	            : Sort.by(sortBy).ascending();

	    Pageable pageable = PageRequest.of(page, size, sort);

	    return repository.findAll(pageable);
	}
	
	

}
