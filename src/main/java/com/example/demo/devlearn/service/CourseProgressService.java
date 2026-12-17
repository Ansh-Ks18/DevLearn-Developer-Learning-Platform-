
package com.example.demo.devlearn.service;

import org.springframework.stereotype.Service;

import com.example.demo.repository.LessonRepository;
import com.example.demo.repository.LessonProgressRepository;

@Service
public class CourseProgressService {

    private final LessonRepository lessonRepository;
    private final LessonProgressRepository progressRepository;

    public CourseProgressService(
            LessonRepository lessonRepository,
            LessonProgressRepository progressRepository) {
        this.lessonRepository = lessonRepository;
        this.progressRepository = progressRepository;
    }

    public double calculateProgress(Integer userId, Integer courseId) {
        long totalLessons = lessonRepository.countByCourseId(courseId);

        if (totalLessons == 0) {
            return 0.0;
        }

        long completedLessons =
            progressRepository.countCompletedByUserAndCourse(userId, courseId);

        return (completedLessons * 100.0) / totalLessons;
    }
}
