package com.vivek.quiz_services.model;


import lombok.Data;

@Data
public class QuizDto {
    String categoryName;
    int numQ;
    String title;
}
