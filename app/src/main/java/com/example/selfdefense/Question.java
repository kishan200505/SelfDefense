package com.example.selfdefense;

import java.util.List;

public class Question {
    String question;
    String correctAnswer;
    List<String> incorrectAnswers;

    public Question(String question, String correctAnswer, List<String> incorrectAnswers) {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.incorrectAnswers = incorrectAnswers;
    }
}