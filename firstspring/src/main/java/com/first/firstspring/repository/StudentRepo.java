package com.first.firstspring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.first.firstspring.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{
	
}
