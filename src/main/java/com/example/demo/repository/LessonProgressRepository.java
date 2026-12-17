package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.devlearn.model.LessonProgress;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
import java.util.List;

public interface LessonProgressRepository
        extends JpaRepository<LessonProgress, Integer> {

    Optional<LessonProgress> findByUserIdAndLessonId(
            Integer userId, Integer lessonId);

    List<LessonProgress> findByUserId(Integer userId);
    
    @Query("""
    	    SELECT COUNT(lp)
    	    FROM LessonProgress lp, Lesson l
    	    WHERE lp.lessonId = l.id
    	      AND lp.userId = :userId
    	      AND l.courseId = :courseId
    	      AND lp.completed = true
    	    """)
    	long countCompletedByUserAndCourse(
    	    @Param("userId") Integer userId,
    	    @Param("courseId") Integer courseId
    	);
}