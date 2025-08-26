package com.example.selfdefense;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TutorialAdapter extends RecyclerView.Adapter<TutorialAdapter.TutorialViewHolder> {
    private List<Tutorial> tutorialList;
    private Context context; // Needed for starting the YouTube intent

    public TutorialAdapter(List<Tutorial> tutorialList, Context context) {
        this.tutorialList = tutorialList;
        this.context = context;
    }

    @Override
    public TutorialViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tutorial_item, parent, false);
        return new TutorialViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TutorialViewHolder holder, int position) {
        Tutorial tutorial = tutorialList.get(position);
        holder.tutorialTitle.setText(tutorial.getTitle());
        holder.tutorialDescription.setText(tutorial.getDescription());
        holder.tutorialImage.setImageResource(Integer.parseInt(tutorial.getImageUrl()));

        // Handle video button click
        holder.videoButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(tutorial.getVideoUrl()));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tutorialList.size();
    }

    public static class TutorialViewHolder extends RecyclerView.ViewHolder {
        TextView tutorialTitle;
        TextView tutorialDescription;
        ImageView tutorialImage;
        Button videoButton;

        public TutorialViewHolder(View itemView) {
            super(itemView);
            tutorialTitle = itemView.findViewById(R.id.tutorialTitle);
            tutorialDescription = itemView.findViewById(R.id.tutorialDescription);
            tutorialImage = itemView.findViewById(R.id.tutorialImage);
            videoButton = itemView.findViewById(R.id.videoButton);
        }
    }
}