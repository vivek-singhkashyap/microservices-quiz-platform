package com.vivek.quiz_services.repositry;


import com.vivek.quiz_services.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepo extends JpaRepository<Quiz, Integer> {
}
