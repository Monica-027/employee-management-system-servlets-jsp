package com.ems.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet{
	EmployeeService service = new EmployeeService();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		long phone = Long.parseLong(req.getParameter("phone"));
		String department = req.getParameter("department");
		double salary = Double.parseDouble(req.getParameter("salary"));
		
		Employee emp = new Employee(name, email, phone, department, salary);
		boolean isAdded = service.addEmployee(emp);
		req.setAttribute("employee", emp);

		//Adding SUCCESS & ERROR msg to the req
		if(isAdded){
		    req.getSession().setAttribute("success", "Employee Added Successfully!");
		} else {
		    req.getSession().setAttribute("error", "Something went wrong!");
		}

		resp.sendRedirect("viewEmployees");	
	}

}
