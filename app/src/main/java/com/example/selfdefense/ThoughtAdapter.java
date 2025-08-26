package com.example.selfdefense;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ThoughtAdapter extends RecyclerView.Adapter<ThoughtAdapter.ThoughtViewHolder> {
    private List<Thought> thoughtList;

    public ThoughtAdapter(List<Thought> thoughtList) {
        this.thoughtList = thoughtList;
    }

    @Override
    public ThoughtViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.thought_item, parent, false);
        return new ThoughtViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ThoughtViewHolder holder, int position) {
        Thought thought = thoughtList.get(position);
        holder.thoughtText.setText(thought.getText());
    }

    @Override
    public int getItemCount() {
        return thoughtList.size();
    }

    public static class ThoughtViewHolder extends RecyclerView.ViewHolder {
        TextView thoughtText;

        public ThoughtViewHolder(View itemView) {
            super(itemView);
            thoughtText = itemView.findViewById(R.id.thoughtText);
        }
    }
}