package com.example.selfdefense;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private static final String TAG = "QuizActivity";
    private TextView quizTitle;
    private TextView questionText;
    private TextView questionProgress;
    private RadioGroup answerGroup;
    private RadioButton answer1, answer2, answer3, answer4;
    private Button nextButton;
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private String topic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate started");
        try {
            setContentView(R.layout.activity_quiz);
        } catch (Exception e) {
            Log.e(TAG, "Failed to load layout: " + e.getMessage());
            Toast.makeText(this, "Error loading quiz", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Initialize views
        try {
            quizTitle = findViewById(R.id.quizTitle);
            questionText = findViewById(R.id.questionText);
            questionProgress = findViewById(R.id.questionProgress);
            answerGroup = findViewById(R.id.answerGroup);
            answer1 = findViewById(R.id.answer1);
            answer2 = findViewById(R.id.answer2);
            answer3 = findViewById(R.id.answer3);
            answer4 = findViewById(R.id.answer4);
            nextButton = findViewById(R.id.nextButton);
        } catch (Exception e) {
            Log.e(TAG, "Error finding views: " + e.getMessage());
            Toast.makeText(this, "Error initializing quiz", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Get topic
        topic = getIntent().getStringExtra("topic");
        Log.d(TAG, "Received topic: " + topic);
        if (topic == null || topic.isEmpty()) {
            Log.e(TAG, "No topic provided");
            Toast.makeText(this, "Error: No topic selected", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, AwarenessActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        // Set quiz title
        try {
            if (quizTitle != null) {
                quizTitle.setText(topic + " Quiz");
                Log.d(TAG, "Quiz title set to: " + topic + " Quiz");
            } else {
                Log.w(TAG, "quizTitle is null");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error setting quiz title: " + e.getMessage());
        }

        // Set up ActionBar safely
        try {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                Log.d(TAG, "ActionBar set with navigation");
            } else {
                Log.w(TAG, "ActionBar is null, skipping setup");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error setting ActionBar: " + e.getMessage());
        }

        // Load questions
        try {
            questions = getQuestionsForTopic(topic);
            if (questions == null || questions.isEmpty()) {
                Log.e(TAG, "No questions for topic: " + topic);
                Toast.makeText(this, "Error: No questions available", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, AwarenessActivity.class);
                startActivity(intent);
                finish();
                return;
            }
            Log.d(TAG, "Loaded " + questions.size() + " questions");
        } catch (Exception e) {
            Log.e(TAG, "Error loading questions: " + e.getMessage());
            Toast.makeText(this, "Error loading questions", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, AwarenessActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        displayQuestion();

        nextButton.setOnClickListener(v -> {
            Log.d(TAG, "Next button clicked");
            int selectedId = answerGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                RadioButton selected = findViewById(selectedId);
                if (selected.getText().equals(questions.get(currentQuestionIndex).correctAnswer)) {
                    score++;
                }
            } catch (Exception e) {
                Log.e(TAG, "Error processing answer: " + e.getMessage());
                Toast.makeText(this, "Error processing answer", Toast.LENGTH_SHORT).show();
                return;
            }

            currentQuestionIndex++;
            if (currentQuestionIndex < questions.size()) {
                displayQuestion();
            } else {
                Log.d(TAG, "Quiz finished, score: " + score);
                try {
                    Intent intent = new Intent(this, ResultActivity.class);
                    intent.putExtra("score", score);
                    intent.putExtra("total", questions.size());
                    intent.putExtra("topic", topic);
                    startActivity(intent);
                    finish();
                } catch (Exception e) {
                    Log.e(TAG, "Error starting ResultActivity: " + e.getMessage());
                    Toast.makeText(this, "Error showing results", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, AwarenessActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    private void displayQuestion() {
        try {
            Question q = questions.get(currentQuestionIndex);
            if (q == null || q.question == null || q.correctAnswer == null || q.incorrectAnswers == null) {
                Log.e(TAG, "Invalid question at index " + currentQuestionIndex);
                Toast.makeText(this, "Error loading question", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, AwarenessActivity.class);
                startActivity(intent);
                finish();
                return;
            }

            // Set progress
            if (questionProgress != null) {
                questionProgress.setText("Question " + (currentQuestionIndex + 1) + "/" + questions.size());
                questionProgress.setAlpha(0f);
                questionProgress.animate().alpha(1f).setDuration(300).start();
            } else {
                Log.w(TAG, "questionProgress is null");
            }

            // Set question with fade-in
            questionText.setAlpha(0f);
            questionText.setText(q.question);
            questionText.animate().alpha(1f).setDuration(300).start();

            // Set answers
            List<String> answers = new ArrayList<>(q.incorrectAnswers);
            answers.add(q.correctAnswer);
            Collections.shuffle(answers);

            // Apply answers with fade-in
            answer1.setAlpha(0f);
            answer1.setText(answers.get(0));
            answer1.animate().alpha(1f).setDuration(300).start();

            answer2.setAlpha(0f);
            answer2.setText(answers.get(1));
            answer2.animate().alpha(1f).setDuration(300).start();

            answer3.setAlpha(0f);
            answer3.setText(answers.get(2));
            answer3.animate().alpha(1f).setDuration(300).start();

            answer4.setAlpha(0f);
            answer4.setText(answers.get(3));
            answer4.animate().alpha(1f).setDuration(300).start();

            answerGroup.clearCheck();
            Log.d(TAG, "Displayed question " + (currentQuestionIndex + 1) + ": " + q.question);
        } catch (Exception e) {
            Log.e(TAG, "Error displaying question: " + e.getMessage());
            Toast.makeText(this, "Error displaying question", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, AwarenessActivity.class);
            startActivity(intent);
            finish();
        }
    }

    private List<Question> getQuestionsForTopic(String topic) {
        List<Question> questions = new ArrayList<>();
        try {
            switch (topic) {
                case "Clothing Myths":
                    questions.add(new Question("Does clothing cause assaults?", "No, perpetrators do.", List.of("Yes", "Sometimes", "Only at night")));
                    questions.add(new Question("Are revealing clothes an invitation?", "No, consent is required.", List.of("Yes", "Maybe", "It depends")));
                    questions.add(new Question("Do uniforms prevent attacks?", "No, they don’t.", List.of("Yes", "Always", "Mostly")));
                    questions.add(new Question("Can casual clothes reduce risk?", "No, risk is unrelated.", List.of("Yes", "Often", "Somewhat")));
                    questions.add(new Question("Is victim blaming valid?", "No, it’s never justified.", List.of("Yes", "Sometimes", "Rarely")));
                    questions.add(new Question("Do clothes signal intent?", "No, they don’t.", List.of("Yes", "Possibly", "Always")));
                    questions.add(new Question("Are hoodies safer?", "No, clothing doesn’t determine safety.", List.of("Yes", "Usually", "Somewhat")));
                    questions.add(new Question("Can dress codes prevent harm?", "No, they don’t address causes.", List.of("Yes", "Often", "Maybe")));
                    questions.add(new Question("Do outfits affect attacker behavior?", "No, attackers act regardless.", List.of("Yes", "Sometimes", "Always")));
                    questions.add(new Question("Is clothing a defense factor?", "No, awareness is key.", List.of("Yes", "Partially", "Mostly")));
                    break;
                case "Strength Myths":
                    questions.add(new Question("Is self-defense only for the strong?", "No, technique matters more.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Do you need muscles to defend?", "No, leverage is key.", List.of("Yes", "Always", "Often")));
                    questions.add(new Question("Can small people defend themselves?", "Yes, with proper skills.", List.of("No", "Rarely", "Never")));
                    questions.add(new Question("Is strength the main factor?", "No, strategy is crucial.", List.of("Yes", "Usually", "Somewhat")));
                    questions.add(new Question("Do you need to be fit?", "No, anyone can learn.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Is power needed for escapes?", "No, technique works better.", List.of("Yes", "Often", "Always")));
                    questions.add(new Question("Can weak people resist?", "Yes, with training.", List.of("No", "Never", "Seldom")));
                    questions.add(new Question("Is physical size a limit?", "No, skills overcome size.", List.of("Yes", "Usually", "Somewhat")));
                    questions.add(new Question("Do you need stamina?", "No, quick moves suffice.", List.of("Yes", "Always", "Mostly")));
                    questions.add(new Question("Is strength training required?", "No, basics are enough.", List.of("Yes", "Often", "Sometimes")));
                    break;
                case "Safety Myths":
                    questions.add(new Question("Are attacks only at night?", "No, they happen anytime.", List.of("Yes", "Mostly", "Often")));
                    questions.add(new Question("Are you safe in familiar places?", "No, danger can be anywhere.", List.of("Yes", "Always", "Usually")));
                    questions.add(new Question("Do strangers pose the main threat?", "No, known people often do.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Can you always spot danger?", "No, surprises happen.", List.of("Yes", "Often", "Always")));
                    questions.add(new Question("Is home always safe?", "No, risks exist there too.", List.of("Yes", "Mostly", "Usually")));
                    questions.add(new Question("Does walking with someone ensure safety?", "No, it reduces but doesn’t eliminate risk.", List.of("Yes", "Always", "Often")));
                    questions.add(new Question("Are public places risk-free?", "No, vigilance is needed.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Can locks prevent all attacks?", "No, they help but aren’t foolproof.", List.of("Yes", "Always", "Usually")));
                    questions.add(new Question("Is daytime safer?", "No, attacks occur any time.", List.of("Yes", "Mostly", "Often")));
                    questions.add(new Question("Are crowds always safe?", "No, risks persist.", List.of("Yes", "Usually", "Sometimes")));
                    break;
                case "Defense Myths":
                    questions.add(new Question("Is self-defense always violent?", "No, de-escalation is key.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Do you need weapons?", "No, your body is enough.", List.of("Yes", "Always", "Often")));
                    questions.add(new Question("Is fighting back dangerous?", "No, it can deter attackers.", List.of("Yes", "Always", "Mostly")));
                    questions.add(new Question("Is self-defense only physical?", "No, awareness matters too.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Do you need martial arts?", "No, simple moves work.", List.of("Yes", "Always", "Often")));
                    questions.add(new Question("Is self-defense illegal?", "No, you have the right.", List.of("Yes", "Sometimes", "Mostly")));
                    questions.add(new Question("Does training make you invincible?", "No, practice is ongoing.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Is aggression required?", "No, calm responses work.", List.of("Yes", "Always", "Often")));
                    questions.add(new Question("Is self-defense a solo skill?", "No, community helps.", List.of("Yes", "Mostly", "Sometimes")));
                    questions.add(new Question("Does training take years?", "No, basics are quick.", List.of("Yes", "Always", "Often")));
                    break;
                default:
                    Log.e(TAG, "Unknown topic: " + topic);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error in getQuestionsForTopic: " + e.getMessage());
        }
        return questions;
    }

    @Override
    public boolean onSupportNavigateUp() {
        Log.d(TAG, "Navigating up");
        Intent intent = new Intent(this, AwarenessActivity.class);
        startActivity(intent);
        finish();
        return true;
    }
}