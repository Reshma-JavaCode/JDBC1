package com.b72.DA;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.b72.model.Student;
import com.b72.utility.DBConnection;

public class DataAccess implements DataAccessInterface {

	DBConnection db = new DBConnection();
	Connection con = null;
	Scanner sc = new Scanner(System.in);

	public void insertStudent(Student s) {
		con = db.getConnection();

		try {
			

			PreparedStatement ps = con.prepareStatement("insert into student2(sname,marks) values(?,?)");
			ps.setString(1, s.getSname());
			ps.setInt(2, s.getMarks());

			int rows = ps.executeUpdate();

			if (rows > 0)
				System.out.println(rows + " row(s) inserted successfully");
			else
				System.out.println("Something went wrong!!!");

			ps.close();
			con.close();
		}

		catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void displayStudent() {
		con = db.getConnection();

		try {
			PreparedStatement ps = con.prepareStatement("select * from student2");
			ResultSet rs = ps.executeQuery();

			System.out.println("SNO" + " : " + "Student Name" + " : " + "Marks");
			while (rs.next()) {
				int id = rs.getInt("sno");
				String name = rs.getString("sname");
				int marks = rs.getInt("marks");
				System.out.println(id + "   " + name + "   " + marks);
			}
			rs.close();
			ps.close();
			con.close();

		}

		catch (SQLException e) {
			e.printStackTrace();
		}
	}

	
	
/*	public boolean getStudentById(int sno)
	{
	    boolean status = false;

	    try {
	        con = db.getConnection();

	        System.out.println("ID received by method: " + sno);

	        PreparedStatement check =
	            con.prepareStatement("select sno from student2 where sno=?");

	        check.setInt(1, sno);

	        ResultSet rs = check.executeQuery();

	        if(rs.next())
	        {
	            System.out.println("ID FOUND");
	            status = true;
	        }
	        else
	        {
	            System.out.println("ID NOT FOUND");
	        }
	        
	    	    rs.close();
	    	    check.close();
	    	    con.close();
	    	    
	    }
	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    System.out.println("Returning status: " + status);

	    
	    return status;
	}
	
	*/
	
	public boolean getStudentById(int sno)
	{
		boolean status=false;
		
		try {
			//System.out.println("Enter Student id to update:");
			//int id=sc.nextInt();
			
			con = db.getConnection();
			
			PreparedStatement check = con.prepareStatement("select sno from student2 where sno=?");
			check.setInt(1, sno);
			ResultSet rs=check.executeQuery();
			
			if(rs.next())
			{
				status=true;
			}
			
			    rs.close();
			    check.close();
			    con.close();
			    
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	// UpdateStudent
	public void UpdateStudent(int sno,Student s)
		{
			
			try {
				con = db.getConnection();

				//System.out.println("Enter Student id to update:");
				//int id=sc.nextInt();
				
				/*PreparedStatement check = con.prepareStatement("select sno from student2 where sno=?");
				check.setInt(1, sno);
				ResultSet rs=check.executeQuery();
				
				if(rs.next())
				{
				System.out.println("Enter Student name: ");
				String name=sc.next();
				System.out.println("Enter Student marks:");
				int marks=sc.nextInt();*/
							
				PreparedStatement ps = con.prepareStatement("update student2 set sname=?,marks=? where sno=?");
				ps.setString(1, s.getSname());
				ps.setInt(2, s.getMarks());
				ps.setInt(3, sno);
				
				int n=ps.executeUpdate();
				
				if(n>0)
					System.out.println(n+" rows updated..");
				else
					 System.out.println("Update failed.");
					
				ps.close();
				//}
				
				
				//rs.close();
		        //check.close();
		        con.close();
		}
			catch (Exception e) {
				e.printStackTrace();
			}
		}

	// Delete Students
	public void deleteStudent(int sno) {
		con = db.getConnection();

		try {
			//System.out.println("Enter Student id to delete:");
			//int id = sc.nextInt();

			
			PreparedStatement ps = con.prepareStatement("delete from student2 where sno=?");

			ps.setInt(1, sno);

			int n = ps.executeUpdate();

			if (n > 0)
				System.out.println(n + " rows Deleted..");
			else
				System.out.println("Student ID not found !!!");

			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
