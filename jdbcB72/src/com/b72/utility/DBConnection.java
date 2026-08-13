package com.b72.utility;

import java.sql.Connection;
import java.sql.DriverManager;

//To Establish Connection
/*
 * I separated the database connection, database operations, 
 * and user interaction into different classes. 
 * DBConnection is responsible for establishing the connection,
 * DataAccess performs CRUD operations using PreparedStatement, and
 * JDBCOperations handles the menu and user choices. 
 * This improves code organization and maintainability.
 */

public class DBConnection {

	Connection con = null;

	public Connection getConnection() {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch72", "root", "root");
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return con;
	}

}
