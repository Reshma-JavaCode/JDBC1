package com.b72.DA;

import com.b72.model.Student;

public interface DataAccessInterface {

	void insertStudent(Student s);
	void displayStudent();
	boolean getStudentById(int sno);
	void UpdateStudent(int sno,Student s);	
	void deleteStudent(int sno);
	
}
