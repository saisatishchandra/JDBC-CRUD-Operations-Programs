
package com.cgn.jdbcprograms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class CreatingTable {
	
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_url="jdbc:mysql://localhost:3306/jdbc_db";
	static final String username="root";
	static final String password="root";

	public static void main(String[] args) {
		Connection con=null;
		Statement st=null;
		try {
			
			//1. load and register driver
			Class.forName(driver_name);
			
			//2.Establish connection
			con=DriverManager.getConnection(jdbc_url,username,password);
			
			st=con.createStatement();
			
		String query="CREATE TABLE IF NOT EXISTS EMPLOYEE("+"ENO INT AUTO_INCREMENT PRIMARY KEY,"+"ENAME VARCHAR(100),"+"ESAL DECIMAL(10,2),"+"EADDR VARCHAR(50)"+")";
//			String query="DROP TABLE EMPLOYEE";
			st.execute(query);
			System.out.println("Table created");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(st!=null) {
				try {
					st.close();
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}

	}

}
