package com.ems.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@WebServlet("/searchEmployee")
public class SearchEmployeeServlet extends HttpServlet{
	EmployeeService service = new EmployeeService();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String searchValue = req.getParameter("searchValue");
		List<Employee> employees = new ArrayList<>();
		
			if(searchValue!=null && !searchValue.trim().isEmpty()){ 
				try {
					int eid = Integer.parseInt(searchValue);
					
					Employee emp = service.searchEmployee(eid);
					if(emp!=null) {
						employees.add(emp);
					}
				} catch (NumberFormatException e) {
					employees = service.searchByName(searchValue);;
				}
			}	
		
		req.setAttribute("employees", employees);
		
		RequestDispatcher rd = req.getRequestDispatcher("employees.jsp");
		rd.forward(req, resp);
	}

}
