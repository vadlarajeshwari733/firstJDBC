package com.vcube.jdbc;
import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.Statement; 
import java.sql.PreparedStatement;


public class JdbcPreparedStatement {

	public static void main(String[] args) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch56","root","123456789");
//		 PreparedStatement p = c.prepareStatement("insert into product values(?,?,?)");
		 PreparedStatement p = c.prepareStatement("update product set pname=? where pid=?");
		 

		// p.setInt(1,111);
//		 p.setString(2,"book");
		// p.setInt(3,30);
		 p.setString(1,"Marker");
		 p.setInt(2,1);

		 

		 int n = p.executeUpdate();
		 System.out.println(n+"rows affected");

//		 if(n>0) {
//			 System.out.println(n+"rows affected");
//			 
//		 }else {
//			 System.out.println("something went wrong");
//		 }
		 
	//	 int n = s.executeUpdate("");
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
