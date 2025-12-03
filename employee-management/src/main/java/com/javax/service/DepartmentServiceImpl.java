package com.javax.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.javax.dto.DepartmentDto;
import com.javax.entity.Department;
import com.javax.repository.DepartmentRespository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRespository departmentRespository;
	private final ModelMapper modelMapper;

	public DepartmentServiceImpl(DepartmentRespository departmentRespository, ModelMapper modelMapper) {
		this.departmentRespository = departmentRespository;
		this.modelMapper = modelMapper;
	}

	public DepartmentDto addDepartment(DepartmentDto departmentDto) {

		Department department = modelMapper.map(departmentDto, Department.class);

		Department savedDepartment = departmentRespository.save(department);

		DepartmentDto deDto = modelMapper.map(savedDepartment, DepartmentDto.class);

		return deDto;
	}

	public DepartmentDto findDepartmentById(Long id) {

		Department department = departmentRespository.findById(id)
				.orElseThrow(() -> new RuntimeException("Department with given id is not found"));

		// List<EmployeeDto> employees=
		// department.getEmp().stream().map(emp->modelMapper.map(emp,
		// EmployeeDto.class));

		DepartmentDto departmentDto = modelMapper.map(department, DepartmentDto.class);

		return departmentDto;
	}

	@Override
	public List<DepartmentDto> getAllDepartmens() {
		
		
		System.out.println();

		List<Department> department = departmentRespository.findAll();

		List<DepartmentDto> employees = department.stream()
				.map((depart) -> modelMapper.map(depart, DepartmentDto.class)).collect(Collectors.toList());

		return employees;

	}

	@Override
	public DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto) {

		Department department = departmentRespository.findById(id)
				.orElseThrow(() -> new RuntimeException("Department with given id is not found"));

		department.setDepartmentName(departmentDto.getDepartmentName());
		department.setDepartmentDescription(departmentDto.getDepartmentDescription());

		Department saved = departmentRespository.save(department);

		DepartmentDto savedDepartmentDto = modelMapper.map(saved, DepartmentDto.class);

		return savedDepartmentDto;
	}

	public void deleteDepartment(Long id) {
		Department department = departmentRespository.findById(id)
				.orElseThrow(() -> new RuntimeException("Department with given id is not found"));

		departmentRespository.deleteById(id);
	}

}
