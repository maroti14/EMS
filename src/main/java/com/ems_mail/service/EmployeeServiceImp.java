package com.ems_mail.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.ems_mail.dto.EmployeeRequest;
import com.ems_mail.dto.EmployeeResponce;
import com.ems_mail.entity.Employee;
import com.ems_mail.repo.EmployeeRepo;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Slf4j
public class EmployeeServiceImp implements EmployeeService {
	
	private final EmployeeRepo employeeRepo;
	
	private final ModelMapper modelMapper;

	@Override
	public EmployeeResponce createEmployee(EmployeeRequest employeeRequest) {
		Employee employee=	 modelMapper.map(employeeRequest, Employee.class);
		employee.setEmpbirthDate(employeeRequest.getEmpbirthDate());
		
		Employee empSave= employeeRepo.save(employee);
		
		System.out.println("=====================================");
		
		log.info("Employee Created Successfully"+" "+employee.getEmpName());
		System.out.println("=====================================");
		
		return modelMapper.map(empSave, EmployeeResponce.class);
	}

	@Override
	public List<EmployeeResponce> getAllEmployee() {
			List<Employee> employees= employeeRepo.findAll();
			
		return	employees.stream().map(emp->modelMapper.map(emp, EmployeeResponce.class)).toList();
		
	}

	@Override
	public EmployeeResponce updateEmployee(Long empId, EmployeeRequest employeeRequest) {
		Employee employee= employeeRepo.findById(empId)
		.orElseThrow(()-> new RuntimeException("Employee Id Not Exist"));
		
		 modelMapper.map(employeeRequest,employee);
		
		Employee savedEmployee= employeeRepo.save(employee);
		
		return modelMapper.map(savedEmployee, EmployeeResponce.class);
	}

	@Override
	public EmployeeResponce getByIdEmployee(Long empId) {
		Employee employee= employeeRepo.findById(empId).orElseThrow(()-> new RuntimeException("Employee Not FOund"));
		
		
		return modelMapper.map(employee, EmployeeResponce.class);
	}

	@Override
	public EmployeeResponce deleteEmployee(Long empId) {
	Employee employee=	employeeRepo.findById(empId)
		.orElseThrow(()->new RuntimeException("Employee Not Fount"));
	
	employeeRepo.delete(employee);
		
		return modelMapper.map(employee, EmployeeResponce.class);
	}

}
