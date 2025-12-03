package com.javax.dto;

import java.util.List;

public class DepartmentDto {

	private Long id;
	private String departmentName;
	private String departmentDescription;
	private List<EmployeeDto> emp;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentDescription() {
		return departmentDescription;
	}

	public void setDepartmentDescription(String departmentDescription) {
		this.departmentDescription = departmentDescription;
	}

	public List<EmployeeDto> getEmp() {
		return emp;
	}

	public void setEmp(List<EmployeeDto> emp) {
		this.emp = emp;
	}

	public DepartmentDto(Long id, String departmentName, String departmentDescription, List<EmployeeDto> emp) {
		this.id = id;
		this.departmentName = departmentName;
		this.departmentDescription = departmentDescription;
		this.emp = emp;
	}

	public DepartmentDto() {
	}

}
