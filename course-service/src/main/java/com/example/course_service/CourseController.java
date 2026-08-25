package com.example.course_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @GetMapping("/{courseId}")
    public Course getCourse(
            @PathVariable String courseId) {

        if ("C101".equals(courseId)) {
            return new Course(
                    "C101",
                    "Java Full Stack",
                    "6 Months"
            );
        }

        return new Course(
                courseId,
                "Unknown Course",
                "Unknown"
        );
    }
}