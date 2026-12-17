package com.example.demo.devlearn.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.devlearn.model.LessonProgress;
import com.example.demo.repository.LessonProgressRepository;

@Service
public class LessonProgressService {

    private final LessonProgressRepository repository;

    public LessonProgressService(LessonProgressRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LessonProgress markLessonComplete(Integer userId, Integer lessonId) {

        LessonProgress progress = repository
                .findByUserIdAndLessonId(userId, lessonId)
                .orElseGet(LessonProgress::new);

        progress.setUserId(userId);
        progress.setLessonId(lessonId);
        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());

        return repository.save(progress);
    }
}