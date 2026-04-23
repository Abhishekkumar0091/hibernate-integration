package com.cetpa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cetpa.entity.Student;
import com.cetpa.repository.StudentRepository;

@Service
public class StudentService
{
   public StudentService()
   {
	   System.out.println("Service created!");
   }
	@Autowired
	private StudentRepository repository;
	public void saveStudent(Student student) 
	{
		repository.saveRecord(student);
		
	}

	

}
