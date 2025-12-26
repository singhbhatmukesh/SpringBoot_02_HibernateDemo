package com.practice.main.Repository;



import com.practice.main.entities.Student;


public interface DbOperations {
	
	public Student getStudentByRollno(int id);
	public void insertStudent(Student student);

}
