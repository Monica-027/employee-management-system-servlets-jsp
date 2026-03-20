package com.ems.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@WebServlet("/updateEmployee")
//this servlet fetches employee & sends it to update.jsp
public class UpdateEmployeeServlet extends HttpServlet {
	EmployeeService service = new EmployeeService();
	
	//1) GET Employee data & send it in updateFOrm to show as pre-filled
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int eid = Integer.parseInt(req.getParameter("eid"));

		Employee emp = service.searchEmployee(eid);
		
		req.setAttribute("emp", emp);
		
		RequestDispatcher rd = req.getRequestDispatcher("update.jsp");
		rd.forward(req, resp);
	}
	
	//2) Saving Updated emp in DB & redirect employees.jsp page
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int eid = Integer.parseInt(req.getParameter("eid"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		long phone = Long.parseLong(req.getParameter("phone"));
		String department = req.getParameter("department");
		double salary = Double.parseDouble(req.getParameter("salary"));
			
		boolean isUpdated = service.updateEmployee(new Employee(eid, name, email, phone, department, salary));

		if(isUpdated){
		    req.getSession().setAttribute("success", "Employee Added Successfully!");
		} else {
		    req.getSession().setAttribute("error", "Something went wrong!");
		}
		resp.sendRedirect("viewEmployees");
	}

}
