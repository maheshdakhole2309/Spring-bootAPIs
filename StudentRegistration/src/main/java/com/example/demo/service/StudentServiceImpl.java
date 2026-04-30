package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepo;
@Service
public class StudentServiceImpl  implements StudentService {

	@Autowired
	private StudentRepo repo;
	@Override
	public String registerStudent(Student student) {
		Student student2=repo.save(student);
		return "student is Saved"+student2.getId();
	}

	@Override
	public String updateStudent(Student student) {
		Optional<Student>opt=repo.findById(student.getId());
		if(opt.isPresent()) {
			repo.save(student);
		
		return "student info is updated";
	}
				else {
					throw new StudentNotFoundException("student not found");
				}
	}

	@Override
	public List<Student> getAllStudent() {
		return repo.findAll();
	}

	@Override
	public Student getStudentById(long id) {
		return repo.findById(id).orElseThrow();
	}

	@Override
	public String deleteStudents(long id) {
		Optional<Student>opt=repo.findById(id);{
			 if(opt.isPresent()) {
				 repo.deleteById(id);
				 return "student is deleted:";
			 }
		 
		 else 
		 { throw new StudentNotFoundException("daily task not found");
	
		 }}
	}
}