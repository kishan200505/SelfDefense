package com.example.selfdefense;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryViewHolder> {
    private List<Story> storyList;

    public StoryAdapter(List<Story> storyList) {
        this.storyList = storyList;
    }

    @Override
    public StoryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.story_item, parent, false);
        return new StoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(StoryViewHolder holder, int position) {
        Story story = storyList.get(position);
        holder.storyText.setText(story.getStoryText());
        // Comment out Picasso for now
        // Picasso.get()
        //     .load(story.getImageUrl())
        //     .placeholder(R.drawable.ic_launcher_background)
        //     .error(R.drawable.ic_launcher_foreground)
        //     .into(holder.storyImage);
        holder.storyImage.setImageResource(Integer.parseInt(story.getImageUrl()));
    }

    @Override
    public int getItemCount() {
        return storyList.size();
    }

    public static class StoryViewHolder extends RecyclerView.ViewHolder {
        ImageView storyImage;
        TextView storyText;

        public StoryViewHolder(View itemView) {
            super(itemView);
            storyImage = itemView.findViewById(R.id.storyImage);
            storyText = itemView.findViewById(R.id.storyText);
        }
    }
}