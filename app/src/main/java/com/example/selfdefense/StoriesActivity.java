package com.example.selfdefense;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class StoriesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stories);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Stories"); // Headline
        }

        RecyclerView recyclerView = findViewById(R.id.storiesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Story> storyList = new ArrayList<>();
        storyList.add(new Story("I was wearing a hoodie. It didn’t stop the harassment.", String.valueOf(R.drawable.hoodie)));
        storyList.add(new Story("My dress didn’t mean yes. I fought back.", String.valueOf(R.drawable.dress)));
        storyList.add(new Story("Jeans and a t-shirt—still targeted.", String.valueOf(R.drawable.jeans)));
        storyList.add(new Story("A jacket in winter, yet I felt unsafe.", String.valueOf(R.drawable.jacket)));
        storyList.add(new Story("Sweatpants at the gym, not an invitation.", String.valueOf(R.drawable.sweatpants)));
        storyList.add(new Story("A skirt at a party—blamed for it.", String.valueOf(R.drawable.skirt)));
        storyList.add(new Story("Shorts in summer, judged unfairly.", String.valueOf(R.drawable.shorts)));
        storyList.add(new Story("Coat in the rain, still followed.", String.valueOf(R.drawable.coat)));
        storyList.add(new Story("Pajamas at home, nowhere is safe.", String.valueOf(R.drawable.pajamas)));

        StoryAdapter adapter = new StoryAdapter(storyList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}