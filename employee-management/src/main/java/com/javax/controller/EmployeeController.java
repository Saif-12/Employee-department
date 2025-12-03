package com.javax.controller;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javax.dto.EmployeeDto;
import com.javax.service.EmployeeService;

@RestController
@RequestMapping("/api/departments")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@PostMapping("/{departmentId}/employees")
	public ResponseEntity<EmployeeDto> addEmployee(@PathVariable Long departmentId,
			@RequestBody EmployeeDto employeeDto) {
		EmployeeDto savedEmployee = employeeService.createEmployee(departmentId, employeeDto);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
	}

	@GetMapping("/{departmentId}/employees/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long departmentId,
			@PathVariable("id") Long employeeId) throws BadRequestException {
		EmployeeDto employee = employeeService.getEmployeeById(departmentId, employeeId);
		return new ResponseEntity<>(employee, HttpStatus.OK);
	}

	@GetMapping("/{departmentId}/employees")
	public ResponseEntity<List<EmployeeDto>> getAllEmployeesByDepartmentId(@PathVariable Long departmentId) {

		List<EmployeeDto> allEmployeesByDepartmentId = employeeService.getAllEmployeesByDepartmentId(departmentId);

		return new ResponseEntity<>(allEmployeesByDepartmentId, HttpStatus.OK);
	}

	// update employee
	@PutMapping("/{departmentId}/employees/{employeeId}")
	public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long departmentId, @PathVariable Long employeeId,
			@RequestBody EmployeeDto employeeDto) throws BadRequestException {
		EmployeeDto updatedEmployee = employeeService.updateEmployee(departmentId, employeeId, employeeDto);
		return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
	}
	// delete employee

	@DeleteMapping("/{departmentId}/employees/{employeeId}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long departmentId, @PathVariable Long employeeId) {
		employeeService.deleteEmployee(departmentId, employeeId);
		return new ResponseEntity<>("Employee deleted", HttpStatus.OK);
	}

}
