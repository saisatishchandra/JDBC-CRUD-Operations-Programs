package com.cgn.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteTableExample {
		
	static final String jdbc_url="jdbc:mysql://localhost:3306/jdbc_db";
	static final String username="root";
	static final String password="root";
	public static void main(String[] args) {
		try(Connection con=DriverManager.getConnection(jdbc_url,username,password); Statement st=con.createStatement()){
			
			String sql="DROP TABLE IF EXISTS EMPLOYEE";
			st.executeUpdate(sql);
			System.out.println("Table Dropped Successfully");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
