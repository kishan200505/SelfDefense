package com.example.selfdefense;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ThoughtsActivity extends AppCompatActivity {

    private static final String TAG = "ThoughtsActivity";
    private static final String THOUGHTS_PREFS = "ThoughtsPrefs";
    private Map<String, Topic> topics;
    private Spinner dateSpinner;
    private TextView dailyHeadline;
    private RecyclerView recyclerView;
    private ThoughtAdapter adapter;
    private List<Thought> currentThoughts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate started");
        try {
            setContentView(R.layout.activity_thoughts);
        } catch (Exception e) {
            Log.e(TAG, "Failed to load layout: " + e.getMessage());
            Toast.makeText(this, "Error loading thoughts screen", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Share Your Thoughts");
            Log.d(TAG, "ActionBar set with title: Share Your Thoughts");
        } else {
            Log.w(TAG, "ActionBar is null, skipping setup");
        }

        dateSpinner = findViewById(R.id.dateSpinner);
        dailyHeadline = findViewById(R.id.dailyHeadline);
        EditText thoughtInput = findViewById(R.id.thoughtInput);
        Button submitThoughtButton = findViewById(R.id.submitThoughtButton);
        recyclerView = findViewById(R.id.thoughtsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize topics
        topics = loadTopics();
        if (topics.isEmpty()) {
            initializeTopics();
        }

        // Ensure today's topic exists
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        Log.d(TAG, "Today's date: " + today);
        if (!topics.containsKey(today)) {
            topics.put(today, new Topic("What safety topic resonates with you today?", new ArrayList<>()));
            saveTopics();
            Log.d(TAG, "Added topic for today: " + today);
        }

        // Set up spinner with sorted dates (newest first)
        List<String> dates = new ArrayList<>(topics.keySet());
        Collections.sort(dates, Collections.reverseOrder()); // Sort dates in descending order
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, dates);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dateSpinner.setAdapter(spinnerAdapter);

        // Set spinner to today's date
        int todayIndex = dates.indexOf(today);
        if (todayIndex != -1) {
            dateSpinner.setSelection(todayIndex);
            Log.d(TAG, "Set spinner to today: " + today + " at index: " + todayIndex);
        } else {
            Log.w(TAG, "Today's date not found in dates list");
        }

        // Display initial topic and thoughts
        updateUI(today);

        // Spinner selection listener
        dateSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedDate = dates.get(position);
                Log.d(TAG, "Spinner selected date: " + selectedDate);
                updateUI(selectedDate);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Log.w(TAG, "Spinner: Nothing selected");
            }
        });

        // Submit thought
        submitThoughtButton.setOnClickListener(v -> {
            String thoughtText = thoughtInput.getText().toString().trim();
            String selectedDate = dateSpinner.getSelectedItem() != null ? dateSpinner.getSelectedItem().toString() : today;
            if (thoughtText.isEmpty()) {
                Toast.makeText(this, "Please enter a thought", Toast.LENGTH_SHORT).show();
                return;
            }
            Topic topic = topics.get(selectedDate);
            if (topic == null) {
                Log.w(TAG, "Topic for date " + selectedDate + " is null, creating new topic");
                topic = new Topic("What safety topic resonates with you today?", new ArrayList<>());
                topics.put(selectedDate, topic);
            }
            topic.thoughts.add(new Thought(thoughtText));
            if (selectedDate.equals(today)) {
                currentThoughts.add(new Thought(thoughtText));
                adapter.notifyItemInserted(currentThoughts.size() - 1);
            }
            saveTopics();
            thoughtInput.setText("");
            Toast.makeText(this, "Thought Shared", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Thought added for date: " + selectedDate + ", thought: " + thoughtText);
        });
    }

    private void updateUI(String date) {
        Log.d(TAG, "Updating UI for date: " + date);
        Topic topic = topics.get(date);
        if (topic == null) {
            Log.w(TAG, "Topic is null for date: " + date + ", using default");
            topic = new Topic("No topic available", new ArrayList<>());
            topics.put(date, topic);
            saveTopics();
        }
        dailyHeadline.setText("Topic: " + topic.headline);
        currentThoughts = topic.thoughts;
        adapter = new ThoughtAdapter(currentThoughts);
        recyclerView.setAdapter(adapter);
        Log.d(TAG, "Updated UI - Headline: " + topic.headline + ", Thoughts count: " + currentThoughts.size());
    }

    private void initializeTopics() {
        Log.d(TAG, "Initializing topics");
        topics.put("2025-04-14", new Topic("How has self-defense changed your life?", new ArrayList<>()));
        topics.get("2025-04-14").thoughts.add(new Thought("It gave me confidence to walk alone."));
        topics.put("2025-04-13", new Topic("What empowers you to feel safe?", new ArrayList<>()));
        topics.get("2025-04-13").thoughts.add(new Thought("Learning techniques makes me feel strong."));
        saveTopics();
        Log.d(TAG, "Initialized topics: " + topics.size());
    }

    private void saveTopics() {
        SharedPreferences prefs = getSharedPreferences(THOUGHTS_PREFS, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(topics);
        editor.putString("topics", json);
        editor.apply();
        Log.d(TAG, "Saved topics to SharedPreferences");
    }

    private Map<String, Topic> loadTopics() {
        SharedPreferences prefs = getSharedPreferences(THOUGHTS_PREFS, MODE_PRIVATE);
        String json = prefs.getString("topics", null);
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, Topic>>(){}.getType();
        Map<String, Topic> loadedTopics = gson.fromJson(json, type);
        Map<String, Topic> result = loadedTopics != null ? loadedTopics : new HashMap<>();
        Log.d(TAG, "Loaded topics: " + result.size());
        return result;
    }

    @Override
    public boolean onSupportNavigateUp() {
        Log.d(TAG, "Navigating up");
        finish();
        return true;
    }

    private static class Topic {
        String headline;
        List<Thought> thoughts;

        Topic(String headline, List<Thought> thoughts) {
            this.headline = headline;
            this.thoughts = thoughts;
        }
    }
}