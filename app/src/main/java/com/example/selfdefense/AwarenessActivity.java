package com.example.selfdefense;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

public class AwarenessActivity extends AppCompatActivity {

    private static final String TAG = "AwarenessActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate started");
        try {
            setContentView(R.layout.activity_awareness);
        } catch (Exception e) {
            Log.e(TAG, "Failed to load layout: " + e.getMessage());
            Toast.makeText(this, "Error loading quiz topics", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Self-Defense Myths Quiz");
        }

        try {
            Button clothingButton = findViewById(R.id.topicClothingButton);
            Button strengthButton = findViewById(R.id.topicStrengthButton);
            Button safetyButton = findViewById(R.id.topicSafetyButton);
            Button defenseButton = findViewById(R.id.topicDefenseButton);

            clothingButton.setOnClickListener(v -> startQuiz("Clothing Myths"));
            strengthButton.setOnClickListener(v -> startQuiz("Strength Myths"));
            safetyButton.setOnClickListener(v -> startQuiz("Safety Myths"));
            defenseButton.setOnClickListener(v -> startQuiz("Defense Myths"));
        } catch (Exception e) {
            Log.e(TAG, "Error setting button listeners: " + e.getMessage());
            Toast.makeText(this, "Error initializing topics", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void startQuiz(String topic) {
        try {
            Log.d(TAG, "Starting quiz for topic: " + topic);
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("topic", topic);
            startActivity(intent);
        } catch (Exception e) {
            Log.e(TAG, "Failed to start quiz for " + topic + ": " + e.getMessage());
            Toast.makeText(this, "Unable to start quiz", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        Log.d(TAG, "Navigating up");
        finish();
        return true;
    }
}