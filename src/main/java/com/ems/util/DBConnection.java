package com.ems.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	public static final String URL = "jdbc:postgresql://localhost:5432/ems";
	public static final String USERNAME = "postgres";
	public static final String PASSWORD = "postgres";
	
	public static Connection createConnection() {
		Connection conn = null;
		
		try {
			Class.forName("org.postgresql.Driver"); 
			
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); 
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("DB CONNECTION FAILED ❌");
		}
		return conn;
	}
	
}
