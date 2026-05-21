package com.tap.sms.service;

import java.util.List;

import com.tap.sms.dto.StudentDto;

import jakarta.validation.Valid;

public interface StudentService {
	List<StudentDto> getAllStudents();

	 void createStudent(StudentDto student);

	 StudentDto  getStudentById(long studentId);

	 void updateStudent(@Valid StudentDto studentdto);

	 void deleteStudent(long studentId);




	



}
