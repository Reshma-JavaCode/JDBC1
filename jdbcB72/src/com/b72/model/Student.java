package com.b72.model;

//POJO 
public class Student {

	//Private variables
		private int sno;
		private String sname;
		private int marks;
		
		//No arg Constructor
		public Student()
		{
			
		}
		//Parameterized Constructor
		public Student(int sno,String sname,int marks)
		{
			this.sno=sno;
			this.sname=sname;
			this.marks=marks;
		}
		
		//Getters and Setters
		public int getSno() {
			return sno;
		}
		public void setSno(int sno) {
			this.sno = sno;
		}
		public String getSname() {
			return sname;
		}
		public void setSname(String sname) {
			this.sname = sname;
		}
		public int getMarks() {
			return marks;
		}
		public void setMarks(int marks) {
			this.marks = marks;
		}
		
		//toString() overridden from Object class
		public String toString()
		{
			return sno+" : "+sname+" : "+marks;
		}

}
