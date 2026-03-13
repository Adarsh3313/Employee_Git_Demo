package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.demo.exception.EmployeeNotFound;
import com.example.demo.model.Employee;

import com.example.demo.repository.EmployeeRepository;

@Service

public class EmployeeServiceImpl implements EmployeeService {

	@Autowired

	EmployeeRepository repository;

	@Override

	public String saveEmployee(Employee employee) {

		return repository.saveEmployee(employee);

	}

	@Override

	public String updateEmployee(Employee employee) {

		return repository.updateEmployee(employee);

	}

	@Override

	public String deleteEmployee(int empId) {

		return repository.deleteEmployee(empId);

	}

	@Override

	public Employee getEmployee(int empId) throws EmployeeNotFound {
		Optional<Employee> optional = repository.findById(empId);
		Employee emp = optional.get();
		if (optional.isEmpty()) {
			throw new EmployeeNotFound("No Employee Found With Givwn Id");
		} else {
			return optional.get();
		}

	}

	@Override

	public List<Employee> getAllEmployees() {

		return repository.getAllEmployees();

	}

	@Override

	public List<Employee> getEmployeeByDesg(String empDesg) {

		return repository.getEmployeeByDesg(empDesg);

	}

	@Override

	public List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal) {

		return repository.getEmployeeBetweenSal(initialSal, finalSal);

	}

}
