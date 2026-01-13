package com.example.employee_management_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="employees")
public class Employee_entity {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	@Size(min = 3 , max = 50)
	private String name;
	
	@Email
	@NotBlank
	private String email;
	
	@NotNull
	private Double salary;
	
	
	
	
	

	public Employee_entity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee_entity(@NotBlank @Size(min = 3, max = 50) String name, @Email @NotBlank String email,
			@NotNull Double salary) {
		super();
		this.name = name;
		this.email = email;
		this.salary = salary;
	}

	public long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}
	
	

}
