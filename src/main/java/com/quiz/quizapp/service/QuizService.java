package com.quiz.quizapp.service;

import com.quiz.quizapp.model.QuizQuestion;
import com.quiz.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    private final QuizRepository repository;

    public QuizService(QuizRepository repository){
        this.repository = repository;
    }
//    public Objects getQuizQuestions(){
    public List<Map<String, Object>> getQuizQuestions(){
        List<QuizQuestion> questions = repository.findAll();
        List<Map<String,Object>> response = new ArrayList<>();

        for (QuizQuestion q : questions) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());
            map.put("options", Arrays.asList(  q.getOptionA(),
                    q.getOptionB(),q.getOptionC(),q.getOptionD()));
            response.add(map);
        }
        return response;
    }
    public Map<String,Integer> submitQuiz(Map<Integer,String>answers){
        int score = 0;
//        int total = answers.size();
//
//            for (Map.Entry<Integer, String> entry : answers.entrySet()) {
//                QuizQuestion question = repository.findById(entry.getKey());
//                if (question.getCorrectOption().equalsIgnoreCase(entry.getValue())) {
//                    score++;
//                }
//            }
//        Map<String, Integer> result = new HashMap<>();
//        result.put("score", score);
//        result.put("total", total);
//
//        return result;

        for(int questionId : answers.keySet()){
            QuizQuestion question = repository.findById(questionId);

            if(question.getCorrectOption().
                    equalsIgnoreCase(answers.get(questionId))){
                score++;
            }
        }
        Map<String,Integer> response = new HashMap<>();
        response.put("Score",score);
        response.put("Total", answers.size());

        return  response;
      }

      public String addQuestion(QuizQuestion question){
        repository.save(question);
          return "";
      }
}
