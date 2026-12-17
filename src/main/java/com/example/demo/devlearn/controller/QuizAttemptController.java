
package com.example.demo.devlearn.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.devlearn.model.QuizAttempt;
import com.example.demo.repository.QuizAttemptRepository;

@RestController
@RequestMapping("/api/quiz-attempts")
public class QuizAttemptController {

    private final QuizAttemptRepository quizAttemptRepository;

    public QuizAttemptController(
            QuizAttemptRepository quizAttemptRepository) {
        this.quizAttemptRepository = quizAttemptRepository;
    }

    @GetMapping("/user/{userId}")
    public List<QuizAttempt> getAttemptsByUser(
            @PathVariable Integer userId) {

        System.out.println("Quiz history endpoint called for user: " + userId);

        return quizAttemptRepository
                .findByUserIdOrderByAttemptedAtDesc(userId);
    }
    



}
