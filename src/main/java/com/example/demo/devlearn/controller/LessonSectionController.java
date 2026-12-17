
package com.example.demo.devlearn.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.devlearn.model.LessonSection;
import com.example.demo.repository.LessonSectionRepository;

@RestController
@RequestMapping("/api/courses/{courseId}/lessons/{lessonId}/sections")
public class LessonSectionController {

    private final LessonSectionRepository lessonSectionRepository;

    public LessonSectionController(
            LessonSectionRepository lessonSectionRepository) {
        this.lessonSectionRepository = lessonSectionRepository;
    }

    @GetMapping
    public ResponseEntity<List<LessonSection>> getSections(
            @PathVariable Integer courseId,
            @PathVariable Integer lessonId) {

        List<LessonSection> sections =
                lessonSectionRepository
                    .findByLesson_IdOrderBySectionOrderAsc(lessonId);

        return ResponseEntity.ok(sections);
    }
}
