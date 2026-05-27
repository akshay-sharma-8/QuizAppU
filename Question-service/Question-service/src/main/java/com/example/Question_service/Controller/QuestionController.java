package com.example.Question_service.Controller;



import com.example.Question_service.Model.QuestionModel;
import com.example.Question_service.Model.QuestionWapper;
import com.example.Question_service.Model.Response;
import com.example.Question_service.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("questions")
public class QuestionController {

    @Autowired
    QuestionService questionservice;

    @Autowired
    Environment environment;

    @GetMapping("/allquestions")
    public ResponseEntity<List<QuestionModel>> questions(){
        return questionservice.getAllQuestions();

    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<QuestionModel>> Category(@PathVariable("category") String category){
         return questionservice.getQuestionsByCategory(category);
    }


    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody QuestionModel questionModel){
        return  questionservice.addquestion(questionModel);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String category , @RequestParam Integer numQ){
        return questionservice.getQuestionForQuiz(category,numQ);
    }



    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWapper>> getQuestionFromId(@RequestBody List<Integer> questionsid){

        System.out.println(environment.getProperty("local.server.port"));
        return questionservice.getQuestionFromId(questionsid);
    }


    @PostMapping("/getscore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response){
        return questionservice.getScore(response);

    }

}
