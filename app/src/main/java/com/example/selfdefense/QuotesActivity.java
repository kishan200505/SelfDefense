package com.example.selfdefense;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QuotesActivity extends AppCompatActivity {

    private static final String QUOTES_PREFS = "QuotesPrefs";
    private static final String QUOTES_SET = "quotesSet";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quotes);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Daily Quotes"); // Headline
        }

        RecyclerView recyclerView = findViewById(R.id.quotesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        EditText quoteInput = findViewById(R.id.quoteInput);
        Button submitQuoteButton = findViewById(R.id.submitQuoteButton);

        // Load saved quotes
        SharedPreferences prefs = getSharedPreferences(QUOTES_PREFS, MODE_PRIVATE);
        Set<String> savedQuotes = prefs.getStringSet(QUOTES_SET, new HashSet<>());
        List<Quote> quoteList = new ArrayList<>();
        quoteList.add(new Quote("‘Strength is not in size, but in will.’")); // Default
        quoteList.add(new Quote("‘You are your own first line of defense.’")); // Default
        for (String quote : savedQuotes) {
            quoteList.add(new Quote(quote));
        }

        QuoteAdapter adapter = new QuoteAdapter(quoteList);
        recyclerView.setAdapter(adapter);

        // Submit new quote
        submitQuoteButton.setOnClickListener(v -> {
            String newQuote = quoteInput.getText().toString().trim();
            if (newQuote.isEmpty()) {
                Toast.makeText(this, "Please enter a quote", Toast.LENGTH_SHORT).show();
            } else {
                quoteList.add(new Quote(newQuote));
                adapter.notifyItemInserted(quoteList.size() - 1);
                quoteInput.setText(""); // Clear input

                // Save to SharedPreferences
                Set<String> updatedQuotes = new HashSet<>(savedQuotes);
                updatedQuotes.add(newQuote);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putStringSet(QUOTES_SET, updatedQuotes);
                editor.apply();

                Toast.makeText(this, "Quote added!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}