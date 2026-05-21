package com.tap.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tap.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
