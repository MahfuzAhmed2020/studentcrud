package com.example.studentcrud.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;



@RestController
@RequestMapping("/students")
public class StudentController {


    private final StudentService studentService;



    // Constructor Injection
    public StudentController(StudentService studentService) {

        this.studentService = studentService;

    }



    // CREATE STUDENT
    @PostMapping
    public Student createStudent(@RequestBody Student student) {

        return studentService.createStudent(student);

    }



    // GET ALL STUDENTS
    @GetMapping
    public List<Student> getAllStudents() {

        return studentService.getAllStudents();

    }



    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {

        return studentService.getStudentById(id);

    }



    // UPDATE STUDENT
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {


        return studentService.updateStudent(id, student);

    }



    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        return studentService.deleteStudent(id);

    }

}