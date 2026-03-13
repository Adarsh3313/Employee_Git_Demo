
package com.example.demo.repository;
 
import java.util.List;
import java.util.Optional;

import com.example.demo.model.Employee;
 
public interface EmployeeRepository { // persist(),merge(),remove(),find() -->1 row operation
										// createQuery()-->for multi row operations
 
	public abstract String saveEmployee(Employee employee);// persist()
 
	public abstract String updateEmployee(Employee employee);// merge()
 
	public abstract String deleteEmployee(int empId);// remove()
 
	public abstract Employee getEmployee(int empId);// find()
 
	public abstract List<Employee> getAllEmployees();// createQuery("query")
 
	public abstract List<Employee> getEmployeeByDesg(String empDesg);//
 
	public abstract List<Employee> getEmployeeBetweenSal(int initialSal, int finalSal);

	public abstract Optional<Employee> findById(int empId);
 
}