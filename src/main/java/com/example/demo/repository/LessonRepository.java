
package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.devlearn.model.Lesson;

public interface LessonRepository
        extends JpaRepository<Lesson, Integer> {
	long countByCourseId(Integer courseId);
	
    List<Lesson> findByCourseIdOrderByLessonOrderAsc(Integer courseId);
}
