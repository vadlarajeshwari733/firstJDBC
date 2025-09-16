package com.vcube.jdbc;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class ConnectDB {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch56", "root", "123456789");
			Statement st = c.createStatement();
			int n = st.executeUpdate("insert into product values(14,'Chalk peace',50)");
			
			if (n > 0) {
				System.out.println(n+" row(s) affected");

			} else {
				System.out.println("something went wrong");

			}

		} catch (Exception e) {// Unhandled exception type SQLException
			System.out.println(e.getMessage());
		//	System.out.println(e);1\


		}

	}
}
