package com.ems_mail.service;

import java.util.List;

import com.ems_mail.dto.EmployeeRequest;
import com.ems_mail.dto.EmployeeResponce;

public interface EmployeeService {
	
	public EmployeeResponce createEmployee(EmployeeRequest employeeRequest);
	
	public List<EmployeeResponce> getAllEmployee();
	
	public EmployeeResponce updateEmployee(Long empId ,EmployeeRequest employeeRequest);
	
	public EmployeeResponce getByIdEmployee(Long empId);
	
	public EmployeeResponce deleteEmployee(Long empId);
	
	

}
