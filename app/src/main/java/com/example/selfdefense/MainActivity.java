package com.example.selfdefense;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate started");
        setContentView(R.layout.activity_main);

        // Set up ActionBar
        try {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Self-Defense");
                Log.d(TAG, "ActionBar set with title: Self-Defense");
            } else {
                Log.w(TAG, "ActionBar is null, skipping setup");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error setting ActionBar: " + e.getMessage());
        }

        // Initialize buttons
        Button mythsButton = findViewById(R.id.mythsButton);
        Button emergencyButton = findViewById(R.id.emergencyButton);
        Button thoughtsButton = findViewById(R.id.thoughtsButton);
        Button storiesButton = findViewById(R.id.storiesButton);
        Button tutorialsButton = findViewById(R.id.tutorialsButton);
        Button communityButton = findViewById(R.id.communityButton);
        Button quotesButton = findViewById(R.id.quotesButton);

        // Set click listeners
        mythsButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: AwarenessActivity");
            Intent intent = new Intent(MainActivity.this, AwarenessActivity.class);
            startActivity(intent);
        });

        emergencyButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: EmergencyActivity");
            Intent intent = new Intent(MainActivity.this, EmergencyActivity.class);
            startActivity(intent);
        });

        thoughtsButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: ThoughtsActivity");
            Intent intent = new Intent(MainActivity.this, ThoughtsActivity.class);
            startActivity(intent);
        });

        storiesButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: StoriesActivity");
            Intent intent = new Intent(MainActivity.this, StoriesActivity.class);
            startActivity(intent);
        });

        tutorialsButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: TutorialsActivity");
            Intent intent = new Intent(MainActivity.this, TutorialsActivity.class);
            startActivity(intent);
        });

        communityButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: CommunityActivity");
            Intent intent = new Intent(MainActivity.this, CommunityActivity.class);
            startActivity(intent);
        });

        quotesButton.setOnClickListener(v -> {
            Log.d(TAG, "Started activity: QuotesActivity");
            Intent intent = new Intent(MainActivity.this, QuotesActivity.class);
            startActivity(intent);
        });
    }
}