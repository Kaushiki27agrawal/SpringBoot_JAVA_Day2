package com.example.day2.controller;

import com.example.day2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @GetMapping("/")
    public StudentModel getStudent(){
        StudentModel student = new StudentModel("Kaushiki","ka@gmail.com",1);
        return student;
    }
}
