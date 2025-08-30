package com.employee.department.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DepartmentController
{
	@PostMapping("/registrationdept")
	public String insertDepartmentDetails() 
	{
		return "Data Inserted";
	}
	@GetMapping("/selectdepartmentdetails")
	public String selectDepartment()
	{
		return "data selected";
	}
	@PutMapping("/updatedepartment")
	public String updateDepartmentDetails()
	{
		return "Data Updated";
	}
	@DeleteMapping("/deleteDepartment")
	public String deleteDepartmentDetails() 
	{
		return "Data Deleted";
	}
}
