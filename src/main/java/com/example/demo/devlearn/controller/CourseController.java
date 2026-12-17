
package com.example.demo.devlearn.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.devlearn.model.Course;

@RestController
public class CourseController {

    private List<Course> getCourseList() {
        return Arrays.asList(
            new Course(1, "Java",
                "Learn Java fundamentals and OOP", "frontend"),

            new Course(2, "Spring Boot",
                "Build backend applications and REST APIs", "backend"),

            new Course(3, "React.js",
                "Learn components, props, state, and hooks", "frontend")
        );
    }

    @GetMapping("/api/courses")
    public List<Course> getCourses() {
        return getCourseList();
    }

    @GetMapping("/api/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable int id) {
        Optional<Course> course = getCourseList()
            .stream()
            .filter(c -> c.getId() == id)
            .findFirst();

        return course
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}
