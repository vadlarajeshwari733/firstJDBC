package com.vcube.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Wrapper;

public class ConnectDATABASE {

	public static void main(String[] args) {
		//push successfully
		try {    //where formName is a static method its expecting string qualified class name
		Class.forName("com.mysql.cj.jdbc.Driver");
		//Unhandled exception type ClassNotFoundException Class is a  class from lava.lang default package from java
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch56","root","123456789");
		//interface Connection  extends Wrapper, AutoCloseable   Statement createStatement() throws SQLException;  PreparedStatement prepareStatement(String sql)
        //throws SQLException;
	    Statement st = con.createStatement();
	    //its a method from Connection interface
//statement is an interface  extends Wrapper, AutoCloseable 
	   int n= st.executeUpdate("insert into product value(30,'Marker',60)");
	   if(n>0) {
			System.out.println("one row(s) affected "+ n);	  
			}else {
				System.out.println("Something went wront");
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		     //java.lang.Throwable.getMessage ()
			
		}
	}

}

//com.mysql.cj.jdbc.Driver refers to the JDBC driver class for MySQL Connector/J, 
//which is the official Java Database Connectivity (JDBC) driver for MySQL. 
//This class is essential for Java applications to connect and interact with MySQL databases.
//database-related code may throw checked exceptions like:

//ClassNotFoundException → when JDBC driver class is not found.
//
//SQLException → when connection/query execution fails.
//
//So you catch all with Exception e.
//Class.forName("com.mysql.cj.jdbc.Driver");
//
//This loads the MySQL JDBC driver class at runtime.
//
//com.mysql.cj.jdbc.Driver is the driver provided by MySQL Connector/J (the official JDBC driver).
//
//Without this, Java won’t know how to talk to MySQL.
//
//Note: In modern JDBC (Java 6+), this step is optional if the driver JAR is in the classpath, because of Service Provider mechanism. But still, people write it for clarity.
//
//4. Connection con = DriverManager.getConnection(...)
//
//DriverManager.getConnection(url, username, password) establishes the actual database connection.
//
//Parameters:
//
//jdbc:mysql://localhost:3306/batch56
//
//jdbc:mysql → protocol
//
//localhost → MySQL is running on your machine
//
//3306 → default MySQL port
//
//batch56 → your database name
//
//"root" → username
//
//"123456789" → password
//
//👉 After this line, your Java program is connected to the database.
//
//5. Statement st = con.createStatement();
//
//Connection.createStatement() gives you a Statement object.
//
//A Statement is used to send SQL queries to the database.
//
//6. int n = st.executeUpdate("insert into product value(30,'Marker',60)");
//
//executeUpdate(...) is used for INSERT, UPDATE, DELETE queries (not SELECT).
//
//It returns an int representing how many rows were affected.
//
//In your case, if the row is inserted → it returns 1.
//
//7. if(n > 0) { ... } else { ... }
//
//If the query succeeded (rows affected > 0), you print success.
//
//Otherwise, you print an error message.
//
//8. catch(Exception e) { System.out.println(e.getMessage()); }
//
//If any error occurs (driver not found, connection issue, SQL error), the program won’t crash.
//
//Instead, it prints the exception message.
//
//⚡ Notes about your comments
//
//✅ Correct: Connection is an interface that extends Wrapper, AutoCloseable.
//
//✅ Correct: Statement is an interface too.
//
//✅ Correct: com.mysql.cj.jdbc.Driver is the MySQL JDBC driver class.
//
//🔑 In Simple Words:
//
//Load JDBC driver (Class.forName)
//
//Connect to DB (DriverManager.getConnection)
//
//Create statement (con.createStatement)
//
//Execute SQL (st.executeUpdate)
//
//Check result (n > 0 ? success : fail)
//
//Handle exceptions
