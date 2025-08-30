package com.employee.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDataValidationException extends RuntimeException
{
	
	private String exceptionmsg;

	public String getExceptionmsg() {
		return exceptionmsg;
	}
	public void setExceptionmsg(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}
	public EmployeeDataValidationException(String exceptionmsg) {
		super();
		this.exceptionmsg = exceptionmsg;
	}
	@Override
	public String toString() {
		return "EmployeeDataValidationException [exceptionmsg=" + exceptionmsg + "]";
	}

}
