package com.tap.sms.mapper;

import com.tap.sms.dto.StudentDto;
import com.tap.sms.entity.Student;

public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student) {
    	return new StudentDto(student.getId(),
    			student.getFirstName(),
    			student.getLastName(),
    			student.getEmail());
    }
    
    public static Student maptoStudent(StudentDto studentdto) {
    	return new Student(studentdto.getId(),
    			studentdto.getFirstName(),
    			studentdto.getLastName(),
    			studentdto.getEmail());
    }
}