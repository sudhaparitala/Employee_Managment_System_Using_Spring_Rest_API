package com.employee.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionClass 
{
	@ExceptionHandler(EmployeeDataValidationException.class)
	public ResponseEntity<String> employeeValidationRealtedException(EmployeeDataValidationException emp) 
	{
		String exceptionmsg=emp.getExceptionmsg();
		return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<String> employeeNotFoundRealtedException(EmployeeNotFoundException enfe) 
	{
		return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
	}
}
