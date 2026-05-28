package com.abhishek.quizapp.Service;

import com.abhishek.quizapp.Dao.QuestionDao;
import com.abhishek.quizapp.Model.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;
    public List<Questions> getAllQuestions(){
       return questionDao.findAll();
    }
}
