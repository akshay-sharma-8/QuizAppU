package com.example.Question_service.Service;



import com.example.Question_service.Model.QuestionModel;
import com.example.Question_service.Model.QuestionWapper;
import com.example.Question_service.Model.Response;
import com.example.Question_service.Repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {


    @Autowired
    QuestionRepo repo;

    public ResponseEntity<List<QuestionModel>> getAllQuestions() {

        try {
            return new  ResponseEntity<>(repo.findAll(),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }

         return new ResponseEntity<>(repo.findAll(),HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<QuestionModel>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(repo.findByCategory(category),HttpStatus.OK);
        }catch ( Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(repo.findByCategory(category),HttpStatus.BAD_REQUEST);

    }




    public ResponseEntity<String> addquestion(QuestionModel questionModel) {

        try {
            repo.save(questionModel);
            return  new ResponseEntity<>("Success",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();

        }
        return  new ResponseEntity<>("Something went wrong",HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<List<Integer>> getQuestionForQuiz(String  category, Integer numQ) {
        List<Integer> questions = repo.findRendomeQuestionsByCategory(category  , numQ);

        return new ResponseEntity<>(questions,HttpStatus.OK);
    }


    public ResponseEntity<List<QuestionWapper>> getQuestionFromId(List<Integer> questionsid){

        List<QuestionWapper> wappers  = new ArrayList<>();
        List<QuestionModel> questions = new ArrayList<>();

        for(Integer id : questionsid){
            questions.add(repo.findById(id).get());

        }

        for(QuestionModel questionModel : questions){
            QuestionWapper questionWapper = new QuestionWapper();
            questionWapper.setId(questionModel.getId());
            questionWapper.setQuestionTitle(questionModel.getQuestionTitle());
            questionWapper.setOption1(questionModel.getOption1());
            questionWapper.setOption2(questionModel.getOption2());
            questionWapper.setOption3(questionModel.getOption3());
            questionWapper.setOption4(questionModel.getOption4());

            wappers.add(questionWapper);
        }

        return new ResponseEntity<>(wappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> response) {



        int result = 0;


        for (Response response1 : response){
            QuestionModel questionModel = repo.findById(response1.getId()).get();
            if(response1.getResponse().equals(questionModel.getRightAnswer())){
                result++;
            }

        }

        return new ResponseEntity<>(result,HttpStatus.OK);
    }
}
