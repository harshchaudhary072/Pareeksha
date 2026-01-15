package com.pareeksha.repo;

import com.pareeksha.model.pareeksha.Question;
import com.pareeksha.model.pareeksha.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface QuestionRepository extends JpaRepository <Question, Long> {

    Set<Question> findByQuiz(Quiz quiz);
}
