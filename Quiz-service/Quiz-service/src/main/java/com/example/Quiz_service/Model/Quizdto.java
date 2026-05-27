package com.example.Quiz_service.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Quizdto {

    private String categoryName;
    private Integer numQuestions;
    private String title;
}
