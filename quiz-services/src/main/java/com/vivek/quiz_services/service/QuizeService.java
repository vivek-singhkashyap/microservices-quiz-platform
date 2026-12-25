package com.vivek.quiz_services.service;


import com.vivek.quiz_services.feign.QuizInterface;
import com.vivek.quiz_services.model.QuestionWrapper;
import com.vivek.quiz_services.model.Quiz;
import com.vivek.quiz_services.model.Response;
import com.vivek.quiz_services.repositry.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizeService {

    @Autowired
    private QuizRepo quizrepo;

    @Autowired
     QuizInterface quizinterface;


    public ResponseEntity<String> createQuize(String category, int numQ, String title) {

        List<Integer> question = quizinterface.getQuestionForQuize(category, numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(question);
        quizrepo.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestions(int id) {
        Quiz quiz = quizrepo.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions = quizinterface.getAllQuestionsForQuize(questionIds);
        return ResponseEntity.ok(questions.getBody());
    }

    public ResponseEntity<Integer> calculateResult(Integer id,List<Response> response) {

        ResponseEntity<Integer> score = quizinterface.getScore(response);

        return score;
    }
}
