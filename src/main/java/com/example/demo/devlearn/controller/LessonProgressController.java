package com.example.demo.devlearn.controller;

import com.example.demo.devlearn.model.LessonProgress;
import com.example.demo.devlearn.service.LessonProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/progress")

public class LessonProgressController {

    private final LessonProgressService progressService;

    public LessonProgressController(
            LessonProgressService progressService) {
        this.progressService = progressService;
    }

    @PostMapping("/complete")
    public ResponseEntity<LessonProgress> markComplete(
            @RequestParam Integer userId,
            @RequestParam Integer lessonId) {

        LessonProgress progress =
                progressService.markLessonComplete(userId, lessonId);

        return ResponseEntity.ok(progress);
    }
}