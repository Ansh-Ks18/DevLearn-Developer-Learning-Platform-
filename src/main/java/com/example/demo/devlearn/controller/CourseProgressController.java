
package com.example.demo.devlearn.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.devlearn.service.CourseProgressService;

@RestController
@RequestMapping("/api/progress")

public class CourseProgressController {

    private final CourseProgressService courseProgressService;

    public CourseProgressController(
            CourseProgressService courseProgressService) {
        this.courseProgressService = courseProgressService;
    }

    @GetMapping("/courses/{courseId}")
    public ResponseEntity<Double> getCourseProgress(
            @PathVariable Integer courseId,
            @RequestParam Integer userId) {

        double progress =
                courseProgressService.calculateProgress(userId, courseId);

        return ResponseEntity.ok(progress);
    }
}
