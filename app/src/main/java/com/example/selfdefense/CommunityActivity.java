package com.example.selfdefense;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;
import java.util.ArrayList;
import java.util.List;

public class CommunityActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_community);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Support Resources");
        }

        Button chatButton = findViewById(R.id.chatButton);
        chatButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://www.facebook.com/groups/selfdefensecommunity"));
            startActivity(intent);
        });

        RecyclerView recyclerView = findViewById(R.id.communityRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Resource> resourceList = new ArrayList<>();
        resourceList.add(new Resource("Cowley College Campus Safety", "phone", "6204415599")); // Placeholder
        resourceList.add(new Resource("National Domestic Violence Hotline", "phone", "8007997233"));
        resourceList.add(new Resource("RAINN Hotline", "phone", "8006564673"));
        resourceList.add(new Resource("Crisis Text Line", "phone", "741741"));
        resourceList.add(new Resource("Suicide Prevention Lifeline", "phone", "988")); // Added
        resourceList.add(new Resource("Self-Defense Resources", "website", "https://www.selfdefenseninja.com"));
        resourceList.add(new Resource("WomensLaw.org", "website", "https://www.womenslaw.org"));
        resourceList.add(new Resource("National Sexual Violence Resource Center", "website", "https://www.nsvrc.org"));
        resourceList.add(new Resource("The Safe Alliance", "website", "https://www.safeaustin.org")); // Added

        ResourceAdapter adapter = new ResourceAdapter(resourceList, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}