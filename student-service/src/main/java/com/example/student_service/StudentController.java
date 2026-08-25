package com.example.student_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @GetMapping("/{studentId}")
    public Student getStudent(
            @PathVariable String studentId) {

        if ("S101".equals(studentId)) {
            return new Student(
                    "S101",
                    "Amit",
                    "Java Full Stack"
            );
        }

        return new Student(
                studentId,
                "Unknown Student",
                "Unknown Course"
        );
    }
}