package com.example.studentcrud.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;



@RestController
@RequestMapping("/students")
@Tag(name = "studentTTTTTTTTTT-controller", description = "Student CRUDDDDDDDDDDDDD APIs")
public class StudentController {


    private final StudentService studentService;



    // Constructor Injection
    public StudentController(StudentService studentService) {

        this.studentService = studentService;

    }



    // CREATE STUDENT
   
    @Operation(summary = "Create aaaaaaaaaaaa new student",
          description = "Creates a new student in the database."
    )
     @ApiResponse(
        responseCode = "201",
        description = "Student created successfully",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Student.class)
        )
    )
     @PostMapping
  public Student createStudent(
    @org.springframework.web.bind.annotation.RequestBody Student student) {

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