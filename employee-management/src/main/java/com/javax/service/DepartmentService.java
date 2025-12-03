package com.javax.service;

import java.util.List;

import com.javax.dto.DepartmentDto;

public interface DepartmentService {
	
	DepartmentDto addDepartment(DepartmentDto departmentDto);
	
	DepartmentDto findDepartmentById(Long id);
	
	List<DepartmentDto> getAllDepartmens();
	
	DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto);
	
	void deleteDepartment(Long id);

}
