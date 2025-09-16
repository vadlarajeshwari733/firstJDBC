package com.vcube.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCconnection01 {
	Connection con = null;

	public Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch56", "root", "123456789");
		} catch (Exception e) {
			System.out.println(e);

		}
		return con;

	}

}
