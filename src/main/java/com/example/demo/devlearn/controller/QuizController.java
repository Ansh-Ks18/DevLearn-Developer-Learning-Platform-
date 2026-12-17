
package com.example.demo.devlearn.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.devlearn.service.QuizService;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // Fetch quiz questions for a lesson
    @GetMapping("/lesson/{lessonId}")
    public Map<String, Object> getQuizByLesson(
            @PathVariable Integer lessonId) {
        return quizService.getQuizByLessonId(lessonId);
    }

    // Submit quiz answers
    @PostMapping("/{quizId}/submit")
    public Map<String, Object> submitQuiz(
            @PathVariable Integer quizId,
            @RequestBody Map<Integer, Integer> answers) {
        return quizService.submitQuiz(quizId, answers);
    }
}
