package com.example.studentcrud.model;

public class Student {

    // Student ID
    private int id;

    // Student name
    private String name;


    // Default constructor
    // Required by Spring
    public Student() {

    }


    // Constructor with values
    public Student(int id, String name) {

        this.id = id;
        this.name = name;

    }


    // Getter for id
    public int getId() {

        return id;

    }


    // Setter for id
    public void setId(int id) {

        this.id = id;

    }


    // Getter for name
    public String getName() {

        return name;

    }


    // Setter for name
    public void setName(String name) {

        this.name = name;

    }

}