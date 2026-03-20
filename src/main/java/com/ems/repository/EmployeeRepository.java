package com.ems.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.util.DBConnection;

// Repository Layer responsible for DB operations
public class EmployeeRepository {
	
	
	//INSERTS NEW EMPLOYEE RECORD INTO DB
	public String insertEmployee(Employee emp) {
		String query = "Insert into employee(name,email,phone,department,salary) values(?,?,?,?,?)";
		try(Connection conn = DBConnection.createConnection();
			PreparedStatement pstm = conn.prepareStatement(query)) {
			
			pstm.setString(1, emp.getName());
			pstm.setString(2, emp.getEmail());
			pstm.setLong(3, emp.getPhone());
			pstm.setString(4, emp.getDepartment());
			pstm.setDouble(5, emp.getSalary());
			pstm.executeUpdate(); 
			return "SUCCESS";
			
		} catch (SQLException e) {
			 if(e.getMessage().toLowerCase().contains("unique")) {
			        return "DUPLICATE_PHONE";
			    }
			e.printStackTrace();
		}
		return "ERROR";
	}
	
	//RETRIEVES ALL EMPLOYEE RECORDS FROM DB
	public List<Employee> viewAllEmployees() {	
		List<Employee> employees = new ArrayList<>();
		String query = "Select * from employee";
		try(Connection conn = DBConnection.createConnection();
			PreparedStatement pstm = conn.prepareStatement(query)) {
			ResultSet rs = pstm.executeQuery();
			
			//Iterate through resultSet and map each row to an Employee object
			while(rs.next()) {
				
				int eid = rs.getInt("eid");
				String name = rs.getString("name");
				String email = rs.getString("email");
				long phone = Long.parseLong(rs.getString("phone"));
				String department = rs.getString("department");
				double salary = rs.getDouble("salary");
				Employee emp = new Employee(eid, name, email, phone, department, salary);
				employees.add(emp);
			}	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees; 
	}
	
	
	//RETRIEVE AN EXISTING RECORD BASED ON ID
	public Employee findById(int id) {
		String query = "Select * from employee where eid = ?";
		
		try(Connection conn = DBConnection.createConnection();
			PreparedStatement pstm = conn.prepareStatement(query)) {
		
			pstm.setInt(1, id); 
			ResultSet rs = pstm.executeQuery();
				if(rs.next()) {	
					int eid = rs.getInt("eid");
					String name = rs.getString("name");
					String email = rs.getString("email");
					long phone = Long.parseLong(rs.getString("phone"));
					String department = rs.getString("department");
					double salary = rs.getDouble("salary");
					
					Employee emp = new Employee(eid, name,email, phone, department, salary);
					return emp;
				}		
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<Employee> findByName(String ename) {
		
		List<Employee> employees = new ArrayList<>();
		String query = "Select * from employee where Lower(name) Like Lower(?)";
		try(Connection conn = DBConnection.createConnection();
			PreparedStatement pstm = conn.prepareStatement(query))
		{
			pstm.setString(1, "%" + ename + "%");
			
			ResultSet rs = pstm.executeQuery();
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String name = rs.getString("name");
				String email = rs.getString("email");
				long phone = Long.parseLong(rs.getString("phone"));
				String department = rs.getString("department");
				double salary = rs.getDouble("salary");
				
				Employee emp = new Employee(eid, name, email, phone, department, salary);
				employees.add(emp);			
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}
	
	//UPDATE AN EXISTING RECORD 
	public boolean updateEmployee(Employee updatedEmp) {
		String query = "Update employee set name = ?, email =?,phone=?, department = ?, salary = ? where eid = ?";

		try(Connection conn = DBConnection.createConnection();
			PreparedStatement pstm = conn.prepareStatement(query)) {

			pstm.setString(1, updatedEmp.getName());
			pstm.setString(2, updatedEmp.getEmail());
			pstm.setLong(3, updatedEmp.getPhone());
			pstm.setString(4, updatedEmp.getDepartment());
			pstm.setDouble(5, updatedEmp.getSalary());
			pstm.setInt(6, updatedEmp.getEid());
		
			int rows = pstm.executeUpdate();
			return rows > 0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	//DELETE A RECORD BASED ON ID
	public boolean deleteEmployee(int eid) {
		String query = "Delete from employee where eid = ?";
		try (Connection conn = DBConnection.createConnection();
			PreparedStatement pstm = conn.prepareStatement(query)){

			pstm.setInt(1, eid);
			int rows = pstm.executeUpdate();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
}
