package com.b72.main;

import java.util.Scanner;
import com.b72.DA.DataAccess;
import com.b72.model.Student;

public class JDBCOperations {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		DataAccess obj=new DataAccess();
		
		//obj.insertStudent();
		//obj.displayStudent();
		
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
			Student s=new Student();
			s.setSname(name);
			s.setMarks(marks);
			obj.insertStudent(s);
		}
		case 2->obj.displayStudent();
		case 3->obj.UpdateStudent();
		case 4->obj.deleteStudent();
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
