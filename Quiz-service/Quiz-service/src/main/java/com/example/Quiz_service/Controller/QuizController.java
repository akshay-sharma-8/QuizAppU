package com.example.Quiz_service.Controller;



import com.example.Quiz_service.Model.QuestionWapper;
import com.example.Quiz_service.Model.Quizdto;
import com.example.Quiz_service.Model.Response;
import com.example.Quiz_service.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

//    @Autowired
//    QuestionService questionService;





    @PostMapping("/create")
    public ResponseEntity<String> quiz(@RequestBody Quizdto quizdto){

        return  quizService.createQuiz(quizdto.getCategoryName(),quizdto.getNumQuestions(),quizdto.getTitle());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWapper>> getbyidQuistions(@PathVariable int id){

        return quizService.getQuizQuestions(id);
    }


    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id , @RequestBody List<Response> response){
        return quizService.calculateresult(id, response);

    }
}
