package com.example.studentcourseapi.controller;

import com.example.studentcourseapi.entity.Student;
import com.example.studentcourseapi.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentService.saveStudent(student);
    }

//    @GetMapping
//    public List<Student> getStudents(){
//        return studentService.getAllStudents();
//    }


    @GetMapping
    public Page<Student> getStudents(Pageable pageable){
        return studentService.getAllStudents(pageable);
    }
}
