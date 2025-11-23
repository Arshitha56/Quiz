package com.example.quiz.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.quiz.Question;
import com.example.quiz.dao.questionRepo;
import com.example.quiz.model.QuestionWrapper;
import com.example.quiz.model.Response;

@Service
public class questionService {

    @Autowired
    questionRepo queRepo;

    public ResponseEntity<List<Question>> allquestions() {
        try {
            return new ResponseEntity<>(queRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(queRepo.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        Question out = queRepo.save(question);
        if (out != null) {
            return new ResponseEntity<>("Question added successfully with id: " + out.getId(),
                    HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Something went wrong", HttpStatus.NO_CONTENT);
        }
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQues) {
        List<Integer> ques = queRepo.findRandomQuestionsByCategory(categoryName, numQues);
        return new ResponseEntity<>(ques, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
