package com.example.studentcourseapi.repository;
import com.example.studentcourseapi.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}