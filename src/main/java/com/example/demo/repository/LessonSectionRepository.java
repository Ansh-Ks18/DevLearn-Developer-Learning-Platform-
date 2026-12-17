
package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.devlearn.model.LessonSection;

public interface LessonSectionRepository
        extends JpaRepository<LessonSection, Integer> {

    List<LessonSection>
        findByLesson_IdOrderBySectionOrderAsc(Integer lessonId);
}
