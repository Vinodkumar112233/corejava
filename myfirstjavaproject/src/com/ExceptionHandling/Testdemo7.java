package com.ExceptionHandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Testdemo7 {

	public static void main(String[] args) throws ClassNotFoundException ,SQLException{
		Connection con = null;
		Statement st = null;
		ResultSet rs = null;
try {
//	Load the Driver: 
	Class.forName("com.mysql.cj.jdbc.Driver");
	
//	Conncection EstablishMent:
	
	 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","root");
	
//	Create Statement: 
	 st = con.createStatement();
	
	String sql = "select * from student";
	 rs = st.executeQuery(sql);
	
	while(rs.next()) {
		System.out.println(rs.getInt(1));
		System.out.println(rs.getString(2));
		System.out.println(rs.getInt(3));
		System.out.println("***********************");
	}
}finally { 
	con.close();
	rs.close();
	st.close(); 
	
}
		
	}

}
