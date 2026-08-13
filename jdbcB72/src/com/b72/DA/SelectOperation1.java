package com.b72.DA;
import java.sql.*;

public class SelectOperation1 {

	public static void main(String[] args) {

		String url="jdbc:mysql://localhost:3306/batch72";
		String uname="root";
		String pwd="root";
		String query="select * from student2";
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.getConnection(url,uname,pwd);
			 System.out.println("Database connected successfully!");

			 PreparedStatement ps=con.prepareStatement(query);
				
			ResultSet rs=ps.executeQuery();
			
			while(rs.next())
			{
				int id= rs.getInt("sno");
				String name=rs.getString("sname");
				int marks=rs.getInt("marks");
				System.out.println(id+" "+name+" "+marks);
			}
			
			rs.close();
			ps.close();
			con.close();
		}
		catch(Exception e)
		{
			System.out.println("Something went wrong!!");
			e.printStackTrace();
		}
		finally {
			
		}
	}

}
