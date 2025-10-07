package com.first.firstspring.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.first.firstspring.entity.Student;
import com.first.firstspring.repository.StudentRepo;

@RestController

public class StudentController {
	@Autowired
	private StudentRepo studentRepo;
	//Create=POSTMapping Read=GetMapping Update PutMapping Delete=DeleteMapping CRUD
	@PostMapping(value="/create")
	public Student createStud(@RequestBody Student student){
		return studentRepo.save(student);
	}
	@GetMapping(value="/read/{id}")
	public Student readStud(@PathVariable int id) {
		return studentRepo.findById(id).get();
	}
	@GetMapping(value="/all") //endpoint
	public List<Student> readAllStud(){
		return studentRepo.findAll();
	}
	@PutMapping(value="/update/{id}")
	public Student updateStud(@PathVariable int id,@RequestBody Student student) {
		Student studentDb =studentRepo.findById(id).get();
		studentDb.setFirstName(student.getFirstName());
		studentDb.setLastName(student.getLastName());
		return studentRepo.save(studentDb);
	}
	@DeleteMapping (value="/del/{id}")
	public int deleteStud(@PathVariable int id) {
		studentRepo.deleteById(id);
		return id;
	}
}