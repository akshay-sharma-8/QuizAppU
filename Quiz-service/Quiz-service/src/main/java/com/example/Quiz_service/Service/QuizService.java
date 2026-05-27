package com.example.Quiz_service.Service;


import com.example.Quiz_service.Model.QuestionModel;
import com.example.Quiz_service.Model.QuestionWapper;
import com.example.Quiz_service.Model.Quiz;
import com.example.Quiz_service.Model.Response;
import com.example.Quiz_service.Repo.QuizRepo;
import com.example.Quiz_service.feign.QuizInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

     @Autowired
     QuizRepo quizRepo;

     @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
         Quiz quiz = new Quiz();
         quiz.setTitle(title);
         quiz.setQuestionIds(questions);
         quizRepo.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }


        public ResponseEntity<List<QuestionWapper>> getQuizQuestions(Integer id) {

          Quiz quiz = quizRepo.findById(id).get();
          List<Integer>  questionids = quiz.getQuestionIds();
          ResponseEntity<List<QuestionWapper>> questionForUser = quizInterface.getQuestionFromId(questionids);



            return  questionForUser;
        }

    public ResponseEntity<Integer> calculateresult(Integer id, List<Response> response) {

        ResponseEntity<Integer> score = quizInterface.getScore(response);
        return score;
    }
}
