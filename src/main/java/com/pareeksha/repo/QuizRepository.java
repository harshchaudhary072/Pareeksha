package com.pareeksha.repo;

import com.pareeksha.model.pareeksha.Category;
import com.pareeksha.model.pareeksha.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {

    public  List<Quiz> findBycategory(Category category);
    //below two methods are for userInterface  not for admin
    public List<Quiz> findByActive(Boolean b);

    public List<Quiz> findByCategoryAndActive(Category c,Boolean b);
}
