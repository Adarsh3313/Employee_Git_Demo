package com.example.demo.repository;
 
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import org.springframework.transaction.annotation.Transactional;
 
import com.example.demo.model.Employee;
 
import jakarta.persistence.EntityManager;

import jakarta.persistence.PersistenceContext;

import jakarta.persistence.TypedQuery;
 
@Repository

@Transactional

public class EmployeeRepositoryImpl implements EmployeeRepository {
 
	@PersistenceContext

	EntityManager entityManager;  // persist,merge,remove,find   // CreateQuery("JPQL")
 
	@Override

	public String saveEmployee(Employee employee) {
 
		entityManager.persist(employee);

		return "Employee saved successfully";

	}
 
	@Override

	public String updateEmployee(Employee employee) {

		entityManager.merge(employee);

		return "Employee updated successfully";
 
	}
 
	@Override

	public String deleteEmployee(int empId) {
 
		entityManager.remove(getEmployee(empId));

		return "Employee removed successfully";

	}
 
	@Override

	public Employee getEmployee(int empId) {
 
		return entityManager.find(Employee.class, empId);

	}
 
	@Override

	public List<Employee> getAllEmployees() {
 
		// select * from cts_emp_info -->mysql


		// select ename from cts_emp_info -->mysql

		// select empName from Employee;//jpql
 
		TypedQuery<Employee> results = entityManager.createQuery("select emp from Employee emp", Employee.class);

		return results.getResultList();

	}
 
	@Override

	public List<Employee> getEmployeeByDesg(String empDesg) {

		TypedQuery<Employee> results = entityManager.createQuery("select emp from Employee emp where emp.empDesg=?1",

				Employee.class);

		results.setParameter(1, empDesg);

		return results.getResultList();

	}
 
	@Override

	public List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal) {

		TypedQuery<Employee> results = entityManager

				.createQuery("select emp from Employee emp where emp.empSal between ?1 and ?2", Employee.class);

		results.setParameter(1, initialSal);

		results.setParameter(2, finalSal);

		return results.getResultList();

	}

	@Override
	public Optional<Employee> findById(int empId) {

		return Optional.empty();
	}
 
}

 