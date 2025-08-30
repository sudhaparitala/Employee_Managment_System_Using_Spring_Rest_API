package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.employee.DAO.EmployeeDAO;
import com.employee.config.EmailConfig;
import com.employee.entity.EmployeeDetails;
import com.employee.exception.EmployeeDataValidationException;
import com.employee.exception.EmployeeNotFoundException;

@Service
public class EmployeeService 
{

	@Autowired
	EmployeeDAO employeeDAO;
	@Autowired
	EmailConfig emailconfig;
	public ResponseEntity<EmployeeDetails> employeeRegistration(EmployeeDetails employeeDetails) 
	{
		List<EmployeeDetails>allEmployeeDetails=employeeDAO.selectAllEmployeeDetails();
		long emailidcount=allEmployeeDetails.stream().filter((employee) -> employee.getEmpemailid().equals(employeeDetails.getEmpemailid())).count();
		if(emailidcount==0)
		{
			EmployeeDetails details=employeeDAO.insertEmployeeDetails(employeeDetails);
			if(details.getEmpid() !=0)
			{
				emailconfig.sendTextMsg(details.getEmpemailid(), details.getEmpname()+"Your Account Created Successfully..");
				return new ResponseEntity<EmployeeDetails>(details,HttpStatus.OK);
			}
			else
			{
				return new ResponseEntity<EmployeeDetails>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}
		else
		{
			throw new EmployeeDataValidationException("Emailid Already Existed");
		}
	}
	public ResponseEntity<EmployeeDetails> getEmployeeByUsingEmailid(String emailid)
	{
		EmployeeDetails employeeDetails=employeeDAO.selectEmployeeDetailsByUsingEmailid(emailid);
		if(employeeDetails!=null)
		{
			return new ResponseEntity<EmployeeDetails>(employeeDetails,HttpStatus.OK);
		}
		else
		{
			throw new EmployeeNotFoundException("No data found");
		}
	}
	public ResponseEntity<String> deleteEmployeeDetailsByUsingEmailid(String emailid)
	{
		if(employeeDAO.deleteEmployeeDetailsByUsingEmailid(emailid)!=0)
		{
			return new ResponseEntity<String>(HttpStatus.OK);
		}
		else
		{
			throw new EmployeeNotFoundException("No Data Found");
		}
		
	}
	public ResponseEntity<EmployeeDetails> updateEmployeeDetails(EmployeeDetails updatedDetails) 
	{
		EmployeeDetails employee=employeeDAO.selectEmployeeDetailsByUsingEmailid(updatedDetails.getEmpemailid());
		if(employee!=null)
		{
			employee.setEmpname(updatedDetails.getEmpname());
			employee.setEmpsalary(updatedDetails.getEmpsalary());
			employee.setEmpdeptno(updatedDetails.getEmpdeptno());
			EmployeeDetails employee1=employeeDAO.insertEmployeeDetails(employee);
			return new ResponseEntity<>(employee1,HttpStatus.OK);
		}
		else
		{
			throw new EmployeeNotFoundException("Employee Not found with email:"+updatedDetails.getEmpemailid());
		}
	}
}
