package com.quiz.quizapp.controller;

import com.quiz.quizapp.model.QuizQuestion;
import com.quiz.quizapp.service.QuizService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private  final QuizService service;

    public QuizController(QuizService service){
        this.service = service;
    }

    @GetMapping("question")
    public ResponseEntity<?> getQuestions(){
        try {
            return ResponseEntity.ok(service.getQuizQuestions());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to fetch questions");
        }
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitQuiz(@RequestBody Map<String,Map<Integer,String>> request){
        try {
            Map<Integer,String> answers = request.get("answers");
            return ResponseEntity.ok(service.submitQuiz(answers));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Invalid Question Id");
        }
    }

    @PostMapping("/question")
    public ResponseEntity<?> addQuestion(@RequestBody QuizQuestion question){
        try {
            service.addQuestion(question);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Question is added Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error in adding the Question");
        }
    }

}
