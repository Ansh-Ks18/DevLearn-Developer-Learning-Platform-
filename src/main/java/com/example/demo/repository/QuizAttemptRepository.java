
package com.example.demo.repository;

import com.example.demo.devlearn.model.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuizAttemptRepository
        extends JpaRepository<QuizAttempt, Integer> {

    List<QuizAttempt> findByUserIdAndQuizIdOrderByAttemptedAtDesc(
            Integer userId, Integer quizId);



List<QuizAttempt> findByUserIdOrderByAttemptedAtDesc(Integer userId);

}
