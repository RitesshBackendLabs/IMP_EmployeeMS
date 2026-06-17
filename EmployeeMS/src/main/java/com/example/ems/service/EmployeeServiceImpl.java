package com.example.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ems.entity.Employee;
import com.example.ems.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository repository;

	@Override
	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElse(null);
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existingEmployee = repository.findById(id).orElse(null);
		if (existingEmployee != null) {
			existingEmployee.setName(employee.getName());
			existingEmployee.setDesignation(employee.getDesignation());
			existingEmployee.setDepartment(employee.getDepartment());
			existingEmployee.setSalary(employee.getSalary());
			existingEmployee.setJoiningDate(employee.getJoiningDate());

			return repository.save(existingEmployee);
		}
		return null;
	}

	@Override
	public void deleteEmployee(Long id) {
		repository.deleteById(id);

	}

	@Override
	public List<Employee> getEmployeeByDepartment(String department) {

		return repository.findByDepartment(department);
	}

	@Override
	public List<Employee> getEmployeeBySalary(Double salary) {
		return repository.findBySalaryGreaterThan(salary);
	}

}
