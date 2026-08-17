package com.b72.main;

import java.util.Scanner;
import com.b72.DA.DataAccess;
import com.b72.model.Student;

public class JDBCOperations {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		DataAccess obj=new DataAccess();
		Student s=new Student();
	//	System.out.println(obj.getStudentById(11));
		
		//obj.insertStudent();
	//	obj.displayStudent();
		
		boolean status=true;
		
		while(status)
		{
		System.out.println("Enter your choice:");
		System.out.println("1.Insertion\n2.Display Student Details\n3.Update\n4.Delete\n5.Exit");
		int choice=sc.nextInt();
		
		
		switch(choice)
		{
		case 1->
		{
			System.out.println("Enter Student name: ");
			String name = sc.next();
			System.out.println("Enter Student marks:");
			int marks = sc.nextInt();
			
			s.setSname(name);
			s.setMarks(marks);
			obj.insertStudent(s);
		}
		case 2->obj.displayStudent();
		case 3->
		{
			System.out.println("Enter Student id to update:");
			int id=sc.nextInt();
			
			if(obj.getStudentById(id)==true)
			{
				System.out.println("Enter Student name: ");
				s.setSname(sc.next());
				System.out.println("Enter Student marks:");
				s.setMarks(sc.nextInt());
				obj.UpdateStudent(id,s);
			}	
			else
			{
				System.out.println("Student ID not found !!!");
			}
		}
		case 4->
		{
			System.out.println("Enter Student id to update:");
			int id=sc.nextInt();
		
			obj.deleteStudent(id);
		
		}
		case 5->{
			status=false;
			 System.out.println("Thank you!");
			//System.exit(0);
		}
		default-> System.out.println("Invalid Choice !!!");
		}
		
	}
		sc.close();
	}

}
