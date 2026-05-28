package com.abhishek.quizapp.Dao;

import com.abhishek.quizapp.Model.Questions;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface QuestionDao extends JpaRepository<Questions,Integer> {

}
