package com.ems_mail.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class EmployeeRequest {

	private String empName;

	private String designation;

	private LocalDate empbirthDate;

}
