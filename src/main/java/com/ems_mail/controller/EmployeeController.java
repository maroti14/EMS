package com.ems_mail.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems_mail.dto.EmployeeRequest;
import com.ems_mail.dto.EmployeeResponce;
import com.ems_mail.service.EmployeeService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	
	@PostMapping
	public ResponseEntity<EmployeeResponce> createEmployee(@RequestBody EmployeeRequest employeeRequest) {
		
		EmployeeResponce employeeResponce= employeeService.createEmployee(employeeRequest);
		
		return new ResponseEntity<EmployeeResponce>(employeeResponce, HttpStatus.CREATED);
		
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeResponce>> getAll(){
		List<EmployeeResponce> employeeResponces = employeeService.getAllEmployee();
		
		return new ResponseEntity<>(employeeResponces,HttpStatus.OK);
	}
	
	@PutMapping("/{empId}")
	public ResponseEntity<EmployeeResponce> updateEmployee(@PathVariable Long empId,@RequestBody EmployeeRequest employeeRequest){
		EmployeeResponce employeeResponce = employeeService.updateEmployee(empId, employeeRequest);
		return new ResponseEntity<>(employeeResponce,HttpStatus.OK);
	}
	
	@GetMapping("/{empId}")
	public ResponseEntity<EmployeeResponce> getById(@PathVariable Long empId){
		EmployeeResponce employeeResponce = employeeService.getByIdEmployee(empId);
		return new ResponseEntity<EmployeeResponce>(employeeResponce,HttpStatus.OK);
	}
	
	@DeleteMapping("/{empId}")
	public ResponseEntity<EmployeeResponce> deleteEmp(@PathVariable Long empId){
		EmployeeResponce employeeResponce = employeeService.deleteEmployee(empId);
		
		return new ResponseEntity<EmployeeResponce>(employeeResponce,HttpStatus.OK);
	}

}
