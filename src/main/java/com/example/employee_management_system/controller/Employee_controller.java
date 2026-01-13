package com.example.employee_management_system.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_management_system.entity.Employee_entity;
import com.example.employee_management_system.service.EmployeeService;


@RestController
@RequestMapping("/employees")
public class Employee_controller {

    @Autowired
    private EmployeeService service;

    @PostMapping("/createEmployee")
    public Employee_entity createEmployee(@RequestBody Employee_entity employee) {
        return service.save(employee);
    }

    @GetMapping("/getById/{id}")
    public Employee_entity getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/getAllEmployees")
    public List<Employee_entity> getAllEmployees() {
        return service.getAllEmployee();
    }

    @PutMapping("/updateEmployee/{id}")
    public Employee_entity updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee_entity employee) {
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.delete_Employee(id);
        return "Employee deleted successfully";
    }
    
    
    @GetMapping("/pagination")
    public Page<Employee_entity> getEmployeesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return service.getEmployeesWithPaginationAndSorting(page, size, sortBy, direction);
    }
    
    
    
}

//post---->
//http://localhost:8080/employees/createEmployee
//{
//	  "name": "John",
//	  "email": "john@gmail.com",
//	  "salary": 50000
//	}
//
//get----->
//http://localhost:8080/employees/getById/1
//	
//	
//getAll----->
//http://localhost:8080/employees/getById/1
//	
//
//put--->
//http://localhost:8080/employees/updateEmployee/1
//
//	
//	
//DELETE--->
//http://localhost:8080/employees/deleteEmployee/1
//	
//	
//Pagination + Sorting---->
//http://localhost:8080/employees/pagination?page=0&size=5&sortBy=id&direction=asc
//
//example variation---->
//
//Page 1, size 10:
///employees/pagination?page=1&size=10
///employees/pagination?sortBy=name&direction=desc
//
//




