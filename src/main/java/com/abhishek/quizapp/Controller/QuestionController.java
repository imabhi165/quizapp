package com.abhishek.quizapp.Controller;

import com.abhishek.quizapp.Service.QuestionService;
import com.abhishek.quizapp.Model.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @RequestMapping("allQuestions")
    public List<Questions> getAllQuestions() {
        return questionService.getAllQuestions();
    }
}