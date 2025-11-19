package com.example.rankwell.servcieImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rankwell.entity.Student;
import com.example.rankwell.repository.StudentRepository;
import com.example.rankwell.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	 @Autowired
	    private StudentRepository studentRepository;

	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	    public Student getStudentById(Long id) {
	        return studentRepository.findById(id).orElse(null);
	    }

	    public Student saveStudent(Student student) {
	        return studentRepository.save(student);
	    }
}
