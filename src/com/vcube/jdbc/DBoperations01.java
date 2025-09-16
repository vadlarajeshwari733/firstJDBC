package com.vcube.jdbc;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class DBoperations01 implements DBOperationsInterface1 {
	JDBCconnection01 jc = new JDBCconnection01();
	Connection c = jc.getConnection();

	public void insertProduct(PojoDemo1 pj) {

		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch56", "root", "123456789");
//			JDBCconnection01 jc = new JDBCconnection01();
//			Connection c = jc.getConnection();
			PreparedStatement p = c.prepareStatement("insert into product values(?,?,?)");
			//prepareStatement is a method from Connection class
			//prepared statement is an interface
			p.setInt(1, pj.getPid());
			p.setString(2, pj.getPname());
			p.setInt(3, pj.getPrice());

			int n = p.executeUpdate();
			if (n > 0) {
				System.out.println(n + "rows affected");
			} else {
				System.out.println("Something went wrong");
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	public void updateProduct(int price,String pName) {
		try {
//			JDBCconnection01 jc = new JDBCconnection01();
//			Connection c = jc.getConnection();
			PreparedStatement ps = c.prepareStatement("update product set price=? where pname =?");
			ps.setInt(1,price);
			ps.setString(2, pName);
			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + "rows affected");
			} else {
				System.out.println("Something went wrong");
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	public void deleteProduct(int pid) {
		try {
//			JDBCconnection01 jc = new JDBCconnection01();
//			Connection c = jc.getConnection();
			PreparedStatement ps = c.prepareStatement("delete from product where pid=?");
			ps.setInt(1, pid);
			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + "rows affected");
			} else {
				System.out.println("Something went wrong");
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());

		}
	}

	public void selectAllProduct() {
		try {
//			JDBCconnection01 jc = new JDBCconnection01();
//			Connection c = jc.getConnection();
			// PreparedStatement ps = c.prepareStatement("select * from product");
			Statement s = c.createStatement();

			ResultSet rs = s.executeQuery("select * from product");
			while (rs.next()) {
				int pid = rs.getInt("pid");
				String pname = rs.getString("pname");
				int price = rs.getInt("price");
//				System.out.println("ProductId: " + pid + "Product Naem: " + pname + "Price: " + price);
				System.out.println(pid + "-- " + pname + "--" + price);

			}
//			s.close();
//			rs.close();
//			c.close();
//			
		} catch (Exception e) {
			System.out.println(e.getMessage());

		}

	}

}


