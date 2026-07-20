package com.example.studentcrud.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.studentcrud.model.Student;


@Repository
public class StudentRepository {


    // Temporary database
    private List<Student> students = new ArrayList<>();



    // CREATE operation
    public Student save(Student student) {

        students.add(student);

        return student;
    }



    // READ operation
    public List<Student> findAll() {

        return students;

    }



    // FIND ONE STUDENT BY ID
    public Student findById(int id) {


        for(Student student : students) {


            if(student.getId() == id) {

                return student;

            }

        }


        return null;

    }



    // UPDATE operation
    public Student update(int id, Student student) {


        for(int i = 0; i < students.size(); i++) {


            if(students.get(i).getId() == id) {


                students.set(i, student);

                return student;

            }

        }


        return null;

    }



    // DELETE operation
    public String delete(int id) {


        for(Student student : students) {


            if(student.getId() == id) {


                students.remove(student);

                return "Student deleted";

            }

        }


        return "Student not found";

    }

}