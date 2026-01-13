package com.example.employee_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employee_management_system.entity.Employee_entity;

@Repository

public interface Employee_repository extends JpaRepository<Employee_entity,Long> {

}
