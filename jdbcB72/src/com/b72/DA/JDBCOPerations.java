package com.b72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class JDBCOPerations {

	public static void main(String[] args) {

		System.out.println("main method started\n");
		
		try {		
			//1.Loading/Registering the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//"com.mysql.jdbc.Driver" is deprecated
			
			//2.connection establishment
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/batch72","root","root");
			
			//3.Statement creation
			Statement st= con.createStatement();
			
			//4.execute and result
			int n= st.executeUpdate("insert into student2(sname,marks) values('Pariha',100)");
			
			if(n>0)
				System.out.println("One Record inserted succesfully");
			else
				System.out.println("Something went wrong!!!");
			
			//5.closing the connection
			con.close();
			
		} 
		
		catch (Exception e) {
			System.out.println(e);
			//java.lang.ClassNotFoundException: com.mysql.jdbc.Driver
			//since, we haven't added jar files
			//jar file: contain JDBC related classes and interfaces
		}
		
		System.out.println("\nmain method end");
		
	}

}
