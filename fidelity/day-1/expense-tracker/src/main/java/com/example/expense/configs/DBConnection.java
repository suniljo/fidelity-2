package com.example.expense.configs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {			
			e.printStackTrace();
		}
	}
	
	public static Connection getDBConnection() {
		try {
			String url = "jdbc:mysql://localhost:3306/expense_db";
			String userName = "root";
			String password = "root";
			
			return DriverManager.getConnection(url, userName, password);
		}catch(SQLException ex) {
			return null;
		}
	}
}
