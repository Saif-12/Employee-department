package com.javax.service;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.coyote.BadRequestException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.javax.dto.EmployeeDto;
import com.javax.entity.Department;
import com.javax.entity.Employee;
import com.javax.repository.DepartmentRespository;
import com.javax.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final DepartmentRespository departmentRespository;

	private final EmployeeRepository employeeRepository;

	private final ModelMapper modelMapper;

	public EmployeeServiceImpl(DepartmentRespository departmentRespository, EmployeeRepository employeeRepository,
			ModelMapper modelMapper) {
		this.departmentRespository = departmentRespository;
		this.employeeRepository = employeeRepository;
		this.modelMapper = modelMapper;
	}

	public EmployeeDto createEmployee(Long departmentId, EmployeeDto employeeDto) {

		Department department = departmentRespository.findById(departmentId)
				.orElseThrow(() -> new RuntimeException("Department id is not present"));

		Employee employee = modelMapper.map(employeeDto, Employee.class);

		employee.setDepartment(department);

		Employee savedEmployee = employeeRepository.save(employee);

		EmployeeDto emDto = modelMapper.map(savedEmployee, EmployeeDto.class);
		emDto.setDepartmentId(departmentId);

		return emDto;
	}

	public EmployeeDto getEmployeeById(Long departmentId, Long employeeId) throws BadRequestException {

		Department department = departmentRespository.findById(departmentId)
				.orElseThrow(() -> new RuntimeException("Department id is not present"));

		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("Employee with requested id is not present!!"));

		if (!employee.getDepartment().getId().equals(department.getId())) {
			throw new BadRequestException("This employee does not belong to department with id" + departmentId);
		}

		EmployeeDto employeeDto = modelMapper.map(employee, EmployeeDto.class);
		employeeDto.setDepartmentId(employee.getDepartment().getId());

		return employeeDto;
	}

	public List<EmployeeDto> getAllEmployeesByDepartmentId(Long departmentId) {

		Department department = departmentRespository.findById(departmentId)
				.orElseThrow(() -> new RuntimeException("Department not found with id" + departmentId));

		List<Employee> employees = employeeRepository.findByDepartmentId(departmentId);

		return employees.stream().map((employee) -> modelMapper.map(employee, EmployeeDto.class))
				.collect(Collectors.toList());
	}

	public EmployeeDto updateEmployee(Long departmentId, Long employeeId, EmployeeDto employeeDto)
			throws BadRequestException {
		Department department = departmentRespository.findById(departmentId)
				.orElseThrow(() -> new RuntimeException("Department id is not present"));

		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("Employee with requested id is not present!!"));

		try {
			if (!employee.getDepartment().getId().equals(department.getId())) {
				throw new BadRequestException("This employee does not belong to this department" + departmentId);
			}
		} catch (BadRequestException e) {
			e.printStackTrace();
		}

		employee.setFirstName(employeeDto.getFirstName());
		employee.setLastName(employeeDto.getLastName());
		employee.setEmail(employeeDto.getEmail());

		Employee saved = employeeRepository.save(employee);
		EmployeeDto savedEmployeeDto = modelMapper.map(saved, EmployeeDto.class);
		savedEmployeeDto.setDepartmentId(departmentId);
		return savedEmployeeDto;
	}

	public void deleteEmployee(Long departmentId, Long employeeId) {

		Department department = departmentRespository.findById(departmentId)
				.orElseThrow(() -> new RuntimeException("Department id is not present"));

		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("Employee with requested id is not present!!"));

		employeeRepository.delete(employee);

	}

}
