package com.example.studentcrud.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;



@Service
public class StudentService {


    private final StudentRepository studentRepository;



    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {

        this.studentRepository = studentRepository;

    }



    // CREATE
    public Student createStudent(Student student) {

        return studentRepository.save(student);

    }



    // READ ALL
    public List<Student> getAllStudents() {

        return studentRepository.findAll();

    }



    // READ ONE
    public Student getStudentById(int id) {

        return studentRepository.findById(id);

    }



    // UPDATE
    public Student updateStudent(int id, Student student) {

        return studentRepository.update(id, student);

    }



    // DELETE
    public String deleteStudent(int id) {

        return studentRepository.delete(id);

    }

}