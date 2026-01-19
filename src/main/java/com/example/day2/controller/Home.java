package com.example.day2.controller;

import com.example.day2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Home {
    @GetMapping("/")
    public ArrayList<StudentModel> getStudent(){
        ArrayList<StudentModel> student=new ArrayList<>();
        StudentModel student1 = new StudentModel("Kaushiki","ka@gmail.com",1);
        student.add(student1);
        StudentModel student2 = new StudentModel("Nitin","Nt@gmail.com",2);
        student.add(student2);
        StudentModel student3 = new StudentModel("Arti","as@gmail.com",3);
        student.add(student3);
        StudentModel student4 = new StudentModel("Dhruv","dj@gmail.com",4);
        student.add(student4);
        StudentModel student5 = new StudentModel("khushi","ks@gmail.com",5);
        student.add(student5);
        return student;
    }
}
