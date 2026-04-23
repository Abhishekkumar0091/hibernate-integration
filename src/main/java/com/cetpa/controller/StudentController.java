package com.cetpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.cetpa.entity.Student;
import com.cetpa.service.StudentService;

@Controller
public class StudentController 
{
	public StudentController() {System.out.println("Controller created!");}
	private StudentService service;
	@Autowired
	public StudentController(StudentService service)
	{
		this.service = service;
	}
	
	@GetMapping
   public String getStudentForm()
   {
	   return "insert-form";
   }
	@PostMapping("/save-record")
	public String saveRecord(Student student)
	{
		service.saveStudent(student);
		return "insert-success";
	}
}
