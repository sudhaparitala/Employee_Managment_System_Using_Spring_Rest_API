package com.employee.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeNotFoundException extends RuntimeException
{
	private String exceptionmsg;

	public String getExceptionmsg() {
		return exceptionmsg;
	}

	public void setExceptionmsg(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}

	public EmployeeNotFoundException(String exceptionmsg) {
		super();
		this.exceptionmsg = exceptionmsg;
	}

	@Override
	public String toString() {
		return "EmployeeNotFoundException [exceptionmsg=" + exceptionmsg + "]";
	}
	
}
