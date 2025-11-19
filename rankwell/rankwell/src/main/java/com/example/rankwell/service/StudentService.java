package com.example.rankwell.service;

import java.util.List;

import com.example.rankwell.entity.Student;

public interface StudentService {

	List<Student> getAllStudents();

	Student getStudentById(Long id);

	Student saveStudent(Student student);

}
