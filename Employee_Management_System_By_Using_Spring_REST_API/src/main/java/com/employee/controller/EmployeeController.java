package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employee.entity.EmployeeDetails;
import com.employee.service.EmployeeService;

/*Rest Controller it is the combination of @Controller,@ResponseBody annotation
 * ->It is used to specify the class is used to handle the request and response
 * ->It is also used to give the response in the form of JSON object*/
@RestController
public class EmployeeController 
{
	@Autowired
	EmployeeService employeeService;
	/*It is used to create the end point for insertion operation*/
	@PostMapping("/registrationemp")
	public ResponseEntity<EmployeeDetails> insertEmployeeDetails(@RequestBody EmployeeDetails employeeDetails) 
	{
		return employeeService.employeeRegistration(employeeDetails);
	}
	/*It is used to create the end point for selection operation*/
	/*Query String declaring the keys and values with the URL
	 * localhost:8080/customerlogin?key=value & key =value &key=value
	 * 
	 * RequestParam is used to get the values from Query String
	 * 
	 * Path Param declaring direct values in the URl
	 * localhost:8080/customerlogin/value/value
	 * 
	 * But while creating the end point we needs to create the keys
	 * Syntax
	 */
	
	/*:-@GetMapping("/customerlogin/{key}/{Key}")
	 * 
	 * @PathVariable is used to get The Values From the path param
	 */
	
	@GetMapping("/selectemployeedetails")
	public ResponseEntity<EmployeeDetails> selectEmployee(@RequestParam("useremailid") String emailid)
	{
		System.out.println(emailid);
		return employeeService.getEmployeeByUsingEmailid(emailid);
	}
	/*It is used to create the end point for update operation*/
	@PutMapping("/updateemployees")
	public ResponseEntity<EmployeeDetails> updateEmployeeDetails(@RequestBody EmployeeDetails updatedEmployee)
	{
		return employeeService.updateEmployeeDetails(updatedEmployee);
	}
	/*It is used to create the end point for delete operation*/
	@DeleteMapping("/deleteEmployee/{emailid}")
	public ResponseEntity<String> deleteEmployeeDetails(@PathVariable("emailid") String useremailid) 
	{
		System.out.println(useremailid);
		return employeeService.deleteEmployeeDetailsByUsingEmailid(useremailid);
	}
}
