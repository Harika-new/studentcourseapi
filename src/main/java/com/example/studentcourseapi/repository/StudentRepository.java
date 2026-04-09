package com.example.studentcourseapi.repository;

import com.example.studentcourseapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository  extends JpaRepository<Student, Long> {


}
