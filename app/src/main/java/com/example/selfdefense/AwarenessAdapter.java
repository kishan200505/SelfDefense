   package com.example.selfdefense;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AwarenessAdapter extends RecyclerView.Adapter<AwarenessAdapter.AwarenessViewHolder> {
    private List<AwarenessFact> factList;

    public AwarenessAdapter(List<AwarenessFact> factList) {
        this.factList = factList;
    }

    @Override
    public AwarenessViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.awareness_item, parent, false);
        return new AwarenessViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AwarenessViewHolder holder, int position) {
        AwarenessFact fact = factList.get(position);
        holder.awarenessFact.setText(fact.getFact());
    }

    @Override
    public int getItemCount() {
        return factList.size();
    }

    public static class AwarenessViewHolder extends RecyclerView.ViewHolder {
        TextView awarenessFact;

        public AwarenessViewHolder(View itemView) {
            super(itemView);
            awarenessFact = itemView.findViewById(R.id.awarenessFact);
        }
    }
}