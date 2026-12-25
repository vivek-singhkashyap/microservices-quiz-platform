package com.vivek.quiz_services.controller;


import com.vivek.quiz_services.model.QuestionWrapper;
import com.vivek.quiz_services.model.QuizDto;
import com.vivek.quiz_services.model.Response;
import com.vivek.quiz_services.service.QuizeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizeController {

    @Autowired
    private QuizeService quizeService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto) {
        return quizeService.createQuize(quizDto.getCategoryName(),quizDto.getNumQ(),quizDto.getTitle()) ;
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuize(@PathVariable Integer id) {
        return quizeService.getQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuize(@PathVariable Integer id, @RequestBody List<Response> response) {
            return quizeService.calculateResult(id,response);
    }
}
