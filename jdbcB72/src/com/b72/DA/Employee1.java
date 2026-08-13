package com.b72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Employee1 {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch72","root","root");
			PreparedStatement ps=con.prepareStatement("select * from emp where sal between ? and ?");
			ps.setInt(1, 2000);
			ps.setInt(2, 5000);
			
			ResultSet rs=ps.executeQuery();
			int countRows=0;
			
			while(rs.next())
			{
				countRows++;
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getInt(6));
			}
			System.out.println("Number of rows returned: "+countRows);
		}
		catch(Exception e)
		{
			System.out.println("Error: "+e.toString());
		}
		
	}

}
