package com.b72.DA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class PreparedStatement2 {

	public static void main(String[] args) {
		
		System.out.println("main method started..");
		Scanner sc=new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/batch72";
		String uname="root";
		String pwd="root";
		String query="insert into student2(sname,marks) values(?,?)";
				
		try {
		
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.getConnection(url,uname,pwd);
			
			for(int i=1;i<6;i++)
			{
				
				System.out.println("Enter name:");
				String name=sc.nextLine();
				
				System.out.println("Enter marks:");
				int marks=sc.nextInt();
				PreparedStatement ps=con.prepareStatement(query);
				ps.setString(1,name);
				ps.setInt(2,marks);
				
				int rows= ps.executeUpdate();
				if(rows>0)
					System.out.println("Row inserted successfully..");
				else
					System.out.println("Something went wrong!!!");
			
				sc.nextLine();
				
			}
			
				
			}catch(Exception e)
			{
				e.printStackTrace();
			}
		
	}

}
