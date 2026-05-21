package com.tap.sms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tap.sms.dto.StudentDto;
import com.tap.sms.entity.Student;
import com.tap.sms.mapper.StudentMapper;
import com.tap.sms.repository.StudentRepository;
import com.tap.sms.service.StudentService;

import jakarta.validation.Valid;

@Service
public  class StudentServiceImpl implements StudentService{
	
	private StudentRepository studentrepository;
	
	public StudentServiceImpl(StudentRepository studentrepository) {
		this.studentrepository=studentrepository;
		
	}
	

	@Override
	public List<StudentDto> getAllStudents() {
		List<Student> students=studentrepository.findAll();
		//conversion of student to Studentdto
		List<StudentDto> studentdtos=students.stream().map((student)->StudentMapper
				.mapToStudentDto(student))
				.collect(Collectors.toList());
		
		return studentdtos;
	}


	@Override
	public void createStudent(StudentDto studentdto) {
		Student student=StudentMapper.maptoStudent(studentdto);
		studentrepository.save(student);
		
	}


	@Override
	public StudentDto getStudentById(long studentId) {
		Student student=studentrepository.findById(studentId).get();
		StudentDto studentdto=StudentMapper.mapToStudentDto(student);
		
		return studentdto;
	}


	@Override
	public void updateStudent(@Valid StudentDto studentdto) {
		studentrepository.save(StudentMapper.maptoStudent(studentdto));
		
		
		
	}


	@Override
	public void deleteStudent(long studentId) {
		studentrepository.deleteById(studentId);
		
	}







}
