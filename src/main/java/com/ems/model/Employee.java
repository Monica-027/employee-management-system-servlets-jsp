package com.ems.model;

public class Employee {
	private int eid;
	private String name;
	private String email;
	private Long phone;
	private String department;
	private double salary;
	
	//Default Constructor
	public Employee() {}
	
	//Constructor to Insert employee
	public Employee(String name, String email, Long phone, String department, double salary) {
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.department = department;
		this.salary = salary;
	}

	//Constructor to retrieve Employee from DB
	public Employee(int eid, String name, String email, Long phone, String department, double salary) {
		this.eid = eid;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.department = department;
		this.salary = salary;
	}
	
	
	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
	    return "Employee [eid=" + eid +
	            ", name=" + name +
	            ", email=" + email +
	            ", phone=" + phone +
	            ", department=" + department +
	            ", salary=" + salary + "]";
	}
	
	
}
