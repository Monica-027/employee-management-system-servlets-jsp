package com.ems.service;

import java.util.List;

import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;

//Service layer for Business Logic
public class EmployeeService {
	
	EmployeeRepository repository = new EmployeeRepository();

	public String addEmployee(Employee emp) {	
		if(emp.getSalary()< 0) {
			return "INVALID_SALARY";
		}
		return repository.insertEmployee(emp);
	}
	
	public List<Employee> fetchEmployees() {	
		return repository.viewAllEmployees();
	}
	
	public Employee searchEmployee(int id) {
		Employee emp = repository.findById(id);
		return emp;
	}
	
	public List<Employee> searchByName(String name) {
		List<Employee> employees = repository.findByName(name);
		return employees;
	}
	
	public boolean updateEmployee(Employee updatedEmp) {
		 return repository.updateEmployee(updatedEmp);	
	}
	
	public boolean deleteEmployee(int eid) {
		return repository.deleteEmployee(eid);	
	}
}
