package com.abhishek.quizapp;

import com.abhishek.quizapp.Dao.QuestionDao;
import com.abhishek.quizapp.Model.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private QuestionDao questionDao;

    @Override
    public void run(String... args) throws Exception {
        if (questionDao.count() > 0) {
            return; // already populated
        }

        Path csv = Paths.get("question.csv");
        if (!Files.exists(csv)) {
            System.out.println("question.csv not found at " + csv.toAbsolutePath());
            return;
        }

        try (BufferedReader br = Files.newBufferedReader(csv)) {
            String line = br.readLine(); // header
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",", -1);
                if (cols.length < 7) continue;
                Questions q = new Questions();
                q.setDifficultylevel(cols[0].trim());
                q.setOption1(cols[1].trim());
                q.setOption2(cols[2].trim());
                q.setOption3(cols[3].trim());
                q.setOption4(cols[4].trim());
                q.setQuestionTitle(cols[5].trim());
                q.setRightAnswer(cols[6].trim());
                questionDao.save(q);
            }
            System.out.println("Loaded initial questions from question.csv");
        } catch (IOException e) {
            System.err.println("Failed to load question.csv: " + e.getMessage());
        }
    }
}
