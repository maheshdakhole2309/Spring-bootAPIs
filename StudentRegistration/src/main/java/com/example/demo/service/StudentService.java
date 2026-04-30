package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Student;

public interface StudentService {

	public String registerStudent(Student student);
	
	public String updateStudent(Student student);
	
	public List<Student> getAllStudent();
	
	public Student getStudentById(long id);
	
	public String deleteStudents(long id);
}
