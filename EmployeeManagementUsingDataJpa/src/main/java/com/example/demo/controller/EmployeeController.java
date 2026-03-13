package com.example.demo.controller;
 
import java.util.List;
 
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
 
@RestController   //@Controller+@ResponseBody
@RequestMapping("/employees")
public class EmployeeController {// http://localhost:1235/employees
 
	
	EmployeeService service;
 
	@GetMapping("/message") // http://localhost:1235/employees/message
 
	public String getMessage() {
		return "leave us we are getting sleep!!!";
	}
 
	@PostMapping("/save") // http://localhost:1235/employees/save        //@RequestBoady : it gives the JSON 
	public String createEmployee(@RequestBody Employee employee) {
		return service.saveEmployee(employee);
	}
 
	@PutMapping("/update") // http://localhost:1235/employees/update
	public String updateEmployee(@RequestBody Employee employee) {
		return service.updateEmployee(employee);
	}
 
	@DeleteMapping("/delete/{id}") // http://localhost:1234/employees/delete/123
	public String removeEmployee(@PathVariable("id") int empId) {
		return service.deleteEmployee(empId);
	}
 
	@GetMapping("/fetch/{empId}") // http://localhost:1235/employees/fetch/123
	public Employee getEmployee(@PathVariable("empId") int empId) throws Throwable {
		return service.getEmployee(empId);
	}
 
	@GetMapping("/fetchAll") // http://localhost:1235/employees/fetchAll
	public List<Employee> getAllEmployees() {
		return service.getAllEmployees();
	}
	@GetMapping("/fetchAllByDesg/{empDesg}") // http://localhost:1235/employees/fetchAllByDesg
	public List<Employee> getllEmployees(@PathVariable("empDesg") String empDesg) {
		return service.getEmployeeByDesg(empDesg);
	}
	@GetMapping("/fetchAllBetween") // http://localhost:1235/employees/fetchAllBetween
	public List<Employee> getllEmployees(@RequestParam("sal1") int intialSal,@RequestParam("sal2") int finalSal) {
		return service.getEmployeeBetweenSal(intialSal,finalSal);
	}
 
}
 
 