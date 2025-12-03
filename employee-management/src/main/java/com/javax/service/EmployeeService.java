package com.javax.service;

import java.util.List;

import org.apache.coyote.BadRequestException;

import com.javax.dto.EmployeeDto;

public interface EmployeeService {

	EmployeeDto createEmployee(Long departmentId, EmployeeDto employeeDto);

	EmployeeDto getEmployeeById(Long departmentId, Long employeeId) throws BadRequestException;

	List<EmployeeDto> getAllEmployeesByDepartmentId(Long departmentId);

	EmployeeDto updateEmployee(Long departmentId, Long employeeId, EmployeeDto employeeDto) throws BadRequestException;
	
	void deleteEmployee(Long departmentId, Long employeeId);

}
