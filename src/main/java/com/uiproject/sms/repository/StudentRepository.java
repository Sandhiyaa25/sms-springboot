package com.uiproject.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uiproject.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
