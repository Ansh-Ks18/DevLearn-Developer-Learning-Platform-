
package com.example.demo.devlearn.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.devlearn.model.Lesson;
import com.example.demo.repository.LessonRepository;

@RestController
@RequestMapping("/api/courses/{courseId}/lessons")
public class LessonController {

    private final LessonRepository lessonRepository;

    public LessonController(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    @GetMapping
    public List<Lesson> getLessonsByCourse(
            @PathVariable Integer courseId) {

        return lessonRepository
                .findByCourseIdOrderByLessonOrderAsc(courseId);
    }

    @GetMapping("/{lessonId}")
    public ResponseEntity<Lesson> getLessonById(
            @PathVariable Integer courseId,
            @PathVariable Integer lessonId) {

        return lessonRepository.findById(lessonId)
                .filter(lesson ->
                    lesson.getCourseId().equals(courseId))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
