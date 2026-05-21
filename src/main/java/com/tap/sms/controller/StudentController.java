package com.tap.sms.controller;

import java.lang.ProcessBuilder.Redirect;
import java.util.List;

import javax.naming.Binding;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tap.sms.dto.StudentDto;
import com.tap.sms.service.StudentService;

import jakarta.validation.Valid;


@Controller
public class StudentController {
	
	private StudentService studentservice;
	
	public StudentController(StudentService studentservive) {
		this.studentservice=studentservive;

	}
	//handler method to handle list of student request
	
	@GetMapping("/students")
	public String listStudents(Model model) {
		List<StudentDto> students=studentservice.getAllStudents();
		model.addAttribute("students", students);
		return "students";
		
		
		
	}
	
	//handler method to handle new student request
	@GetMapping("/students/new")
	public String newStudent(Model model) {
		//student model object to store student from data
		StudentDto studentdto=new StudentDto();
		model.addAttribute("student", studentdto);
		
		return "create-student";
	}
	
	//handler method to handle save student form submit request
	@PostMapping("/students")
	public String saveStudent(@Valid @ModelAttribute("student") StudentDto student,BindingResult result,Model model) {
		
		if(result.hasErrors()) {
			model.addAttribute("student", student);
			return "create-student";
		}
		
		studentservice.createStudent(student);
		return "redirect:/students";
		
	}
	
	//handler method to handle student request method
	@GetMapping("/students/{studentId}/edit")
	public String editStudent(@PathVariable("studentId") long studentId,Model model) {
		
		StudentDto student=studentservice.getStudentById(studentId);
		model.addAttribute("student", student);
		return "edit_student";
		
		
	}
	
	//handler method to handle edit student submit form request
	@PostMapping("/students/{studentId}")
	public String updateStudent(@PathVariable("studentId") long studentId
			,@Valid @ModelAttribute("student") StudentDto studentdto,BindingResult result,Model model) {
		if(result.hasErrors()) {
			model.addAttribute("student", studentdto);
			return "edit_student";
		}
		studentdto.setId(studentId);
		studentservice.updateStudent(studentdto);
		
		return "redirect:/students";
		
	}
	//handler method to handle delete student request
	@GetMapping("/students/{studentId}/delete")
	public String deleteStudent(@PathVariable("studentId") long studentId) {
		studentservice.deleteStudent(studentId);
		
		return "redirect:/students";
		
	}
	
	//handler method to handle view student request
	@GetMapping("/students/{studentId}/view")
	public String viewStudent(@PathVariable("studentId") long studentId , Model model) {
		StudentDto studentDto=studentservice.getStudentById(studentId);
		model.addAttribute("student", studentDto);
		
		
		
		return "view_student";
		
	}
	

}
