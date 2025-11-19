package com.example.rankwell.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.rankwell.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

}
