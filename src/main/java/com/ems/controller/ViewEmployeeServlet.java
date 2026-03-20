package com.ems.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@WebServlet("/viewEmployees")
public class ViewEmployeeServlet extends HttpServlet{
	EmployeeService service = new EmployeeService();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Employee> employees = service.fetchEmployees();
		
		req.setAttribute("employees", employees);
		
		RequestDispatcher rd = req.getRequestDispatcher("employees.jsp");
		rd.forward(req, resp);
	}
}
