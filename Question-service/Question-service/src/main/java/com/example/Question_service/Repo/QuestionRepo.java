package com.example.Question_service.Repo;



import com.example.Question_service.Model.QuestionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<QuestionModel,Integer> {



    List<QuestionModel> findByCategory(String category);


    @Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
    List<Integer> findRendomeQuestionsByCategory(@Param("category")String category,@Param("numQ") int numQ);

//    @Query("SELECT q FROM Quiz quiz JOIN quiz.questions q WHERE quiz.id = :quizId")
//    List<QuestionModel> findQuestionsByQuizId(@Param("quizId") int quizId);

}
