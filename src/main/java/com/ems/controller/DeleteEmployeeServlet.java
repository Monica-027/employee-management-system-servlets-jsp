package com.ems.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.service.EmployeeService;

@WebServlet("/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet {
	
	EmployeeService service = new EmployeeService();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int eid = Integer.parseInt(req.getParameter("eid"));
		boolean isDeleted = service.deleteEmployee(eid);
		if(isDeleted) {
			req.getSession().setAttribute("success", "Employee Deleted successfully!");		
		} else {
			req.getSession().setAttribute("error", "Something went wrong!");
		}
		resp.sendRedirect("viewEmployees");

	}
}
