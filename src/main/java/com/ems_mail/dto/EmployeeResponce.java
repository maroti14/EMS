package com.ems_mail.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class EmployeeResponce {

	private Long employeeId;

	private String empName;

	private String designation;

	private LocalDate empbirthDate;

}
