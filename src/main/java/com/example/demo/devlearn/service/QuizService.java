
package com.example.demo.devlearn.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.devlearn.model.Option;
import com.example.demo.devlearn.model.Question;
import com.example.demo.devlearn.model.Quiz;
import com.example.demo.devlearn.model.QuizAttempt;
import com.example.demo.repository.OptionRepository;
import com.example.demo.repository.QuestionRepository;
import com.example.demo.repository.QuizRepository;
import com.example.demo.repository.QuizAttemptRepository;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final QuizAttemptRepository quizAttemptRepository;

    public QuizService(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            OptionRepository optionRepository,
            QuizAttemptRepository quizAttemptRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.optionRepository = optionRepository;
        this.quizAttemptRepository = quizAttemptRepository;
    }

    // Get quiz questions without exposing correct answers.
    @Transactional(readOnly = true)
    public Map<String, Object> getQuizByLessonId(Integer lessonId) {

        Quiz quiz = quizRepository.findAll()
                .stream()
                .filter(q -> q.getLesson() != null
                        && q.getLesson().getId().equals(lessonId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        "Quiz not found for lesson ID: " + lessonId));

        List<Question> questions = questionRepository.findAll()
                .stream()
                .filter(q -> q.getQuiz() != null
                        && q.getQuiz().getId().equals(quiz.getId()))
                .toList();

        List<Map<String, Object>> questionResults = new ArrayList<>();

        for (Question question : questions) {

            List<Option> options = optionRepository.findAll()
                    .stream()
                    .filter(o -> o.getQuestion() != null
                            && o.getQuestion().getId()
                                    .equals(question.getId()))
                    .toList();

            List<Map<String, Object>> optionResults = new ArrayList<>();

            for (Option option : options) {
                Map<String, Object> optionData = new HashMap<>();
                optionData.put("id", option.getId());
                optionData.put("optionText", option.getOptionText());

                // Do not expose the correct answer before submission.
                optionResults.add(optionData);
            }

            Map<String, Object> questionData = new HashMap<>();
            questionData.put("id", question.getId());
            questionData.put("questionText", question.getQuestionText());
            questionData.put("questionOrder", question.getQuestionOrder());
            questionData.put("options", optionResults);

            questionResults.add(questionData);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("quizId", quiz.getId());
        result.put("title", quiz.getTitle());
        result.put("description", quiz.getDescription());
        result.put("lessonId", lessonId);
        result.put("questions", questionResults);

        return result;
    }

    // Evaluate answers, save the attempt, and return the review.
    @Transactional
    public Map<String, Object> submitQuiz(
            Integer quizId,
            Map<Integer, Integer> submittedAnswers) {

        if (submittedAnswers == null) {
            throw new IllegalArgumentException("Answers are required.");
        }

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() ->
                        new RuntimeException("Quiz not found: " + quizId));

        List<Question> questions = questionRepository.findAll()
                .stream()
                .filter(q -> q.getQuiz() != null
                        && q.getQuiz().getId().equals(quiz.getId()))
                .toList();

        if (questions.isEmpty()) {
            throw new IllegalStateException("This quiz has no questions.");
        }

        Set<Integer> questionIds = new HashSet<>();

        for (Question question : questions) {
            questionIds.add(question.getId());
        }

        if (!submittedAnswers.keySet().equals(questionIds)) {
            throw new IllegalArgumentException(
                    "Submit exactly one answer for every quiz question.");
        }

        int score = 0;
        List<Map<String, Object>> review = new ArrayList<>();

        for (Question question : questions) {

            Integer selectedOptionId =
                    submittedAnswers.get(question.getId());

            if (selectedOptionId == null) {
                throw new IllegalArgumentException(
                        "Every question must have an answer.");
            }

            List<Option> options = optionRepository.findAll()
                    .stream()
                    .filter(o -> o.getQuestion() != null
                            && o.getQuestion().getId()
                                    .equals(question.getId()))
                    .toList();

            Option selectedOption = options.stream()
                    .filter(o -> o.getId().equals(selectedOptionId))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Selected option does not belong to question ID: "
                                    + question.getId()));

            Option correctOption = options.stream()
                    .filter(o -> Boolean.TRUE.equals(o.getIsCorrect()))
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException(
                            "No correct option configured for question ID: "
                                    + question.getId()));

            boolean correct =
                    Boolean.TRUE.equals(selectedOption.getIsCorrect());

            if (correct) {
                score++;
            }

            Map<String, Object> answerReview = new HashMap<>();
            answerReview.put("questionId", question.getId());
            answerReview.put("questionText", question.getQuestionText());
            answerReview.put("selectedOptionId", selectedOption.getId());
            answerReview.put("selectedOptionText",
                    selectedOption.getOptionText());
            answerReview.put("correctOptionId", correctOption.getId());
            answerReview.put("correctOptionText",
                    correctOption.getOptionText());
            answerReview.put("correct", correct);

            review.add(answerReview);
        }

        int totalQuestions = questions.size();
        double accuracy = (score * 100.0) / totalQuestions;

        // Save this quiz attempt in the database.
        QuizAttempt attempt = new QuizAttempt();
        attempt.setUserId(7); // Temporary test user until authentication.
        attempt.setQuiz(quiz);
        attempt.setScore(score);
        attempt.setTotalQuestions(totalQuestions);

        quizAttemptRepository.save(attempt);

        // Return the result to React.
        Map<String, Object> result = new HashMap<>();
        result.put("quizId", quiz.getId());
        result.put("totalQuestions", totalQuestions);
        result.put("score", score);
        result.put("accuracy", Math.round(accuracy * 100.0) / 100.0);
        result.put("review", review);

        return result;
    }
}
