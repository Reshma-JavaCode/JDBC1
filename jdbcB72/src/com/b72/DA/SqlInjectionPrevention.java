package com.b72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class SqlInjectionPrevention {

	public static void main(String[] args) {

		// jdbc:mysql://localhost:3306/batch72
		String url="jdbc:mysql://localhost:3306/batch72";
		String uname="root";
		String pwd="root";
		String query="insert into student2(sname,marks) values(?,?)";
				
		try {
		
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.getConnection(url,uname,pwd);
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setString(1, "Vijaya");
			ps.setInt(2, 120);
			
			int n=ps.executeUpdate();
			
			 if(n>0)
				 System.out.println("inserted successful");
			 else
				 System.out.println("Something went wrong!!!");
		
		} 

		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
