package com.example.selfdefense;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Quiz Results");
        }

        TextView resultText = findViewById(R.id.resultText);
        TextView emojiText = findViewById(R.id.emojiText);
        Button retryButton = findViewById(R.id.retryButton);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 10);
        resultText.setText("Your Score: " + score + "/" + total);

        // Set emoji based on score
        if (score == 10) {
            emojiText.setText("🎉");
        } else if (score >= 9) {
            emojiText.setText("😊");
        } else if (score >= 7) {
            emojiText.setText("🙂");
        } else if (score >= 5) {
            emojiText.setText("😐");
        } else {
            emojiText.setText("😕");
        }

        retryButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, AwarenessActivity.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}