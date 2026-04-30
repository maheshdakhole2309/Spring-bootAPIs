package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/register")
public class StudentController {

	@Autowired
	private StudentService service; 
	
	@PostMapping("/create")
	public  ResponseEntity<String> registerStudent(@RequestBody Student student) {
		String msg=service.registerStudent(student);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}

	@GetMapping("/all")
	public ResponseEntity<List<Student>>getAllStudents(){
		List student=service.getAllStudent();
		return new ResponseEntity<>(student,HttpStatus.OK);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Student>getStudentById(@PathVariable int id){
		Student dailytask=service.getStudentById(id);
		return new ResponseEntity<>(dailytask,HttpStatus.OK);
	}
	
	

	@PutMapping("/update")
	public ResponseEntity<String>updateStudent(@RequestBody Student student){
		String msg=service.updateStudent(student);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?>deleteStudent(@PathVariable int id){
		String msg=service.deleteStudents(id);
		return new  ResponseEntity<>(msg,HttpStatus.OK);
	}
	
}
