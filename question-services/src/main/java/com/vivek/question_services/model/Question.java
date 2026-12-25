package com.vivek.question_services.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "question")

@JsonPropertyOrder({
        "id", "category", "difficultyLevel", "questionTitle",
        "option1", "option2", "option3", "option4",
        "rightAnswer"

})
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String category;
    private String difficultyLevel;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String rightAnswer;

}
