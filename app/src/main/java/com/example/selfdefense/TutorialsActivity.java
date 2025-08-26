package com.example.selfdefense;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class TutorialsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tutorials);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Self-Defense Tutorials"); // Headline
        }

        RecyclerView recyclerView = findViewById(R.id.tutorialsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Tutorial> tutorialList = new ArrayList<>();
        tutorialList.add(new Tutorial("Groin Attack", "Swiftly kick or knee the groin area.", String.valueOf(R.drawable.groin_attack), "https://www.youtube.com/watch?v=yfcLP2PiBkw"));
        tutorialList.add(new Tutorial("Wrist Lock", "Twist the attacker’s wrist to escape.", String.valueOf(R.drawable.wristlock), "https://www.youtube.com/shorts/eNibWJkxILU"));
        tutorialList.add(new Tutorial("Elbow Jab", "Strike with your elbow to the face.", String.valueOf(R.drawable.elbow_jab), "https://www.youtube.com/shorts/lna2H4h8XFw"));
        tutorialList.add(new Tutorial("Eye Strike", "Use fingers to target the eyes.", String.valueOf(R.drawable.eye_strike), "https://www.youtube.com/watch?v=DiLdYNpAadY"));
        tutorialList.add(new Tutorial("Palm Strike", "Push your palm into the nose.", String.valueOf(R.drawable.palm_strike), "https://www.youtube.com/shorts/Cp9vm5vDqlg"));
        tutorialList.add(new Tutorial("Knee Strike", "Lift your knee to the stomach.", String.valueOf(R.drawable.knee_strike), "https://www.youtube.com/shorts/stjcCpCc_ds"));

        TutorialAdapter adapter = new TutorialAdapter(tutorialList, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}