package com.example.selfdefense;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ResourceAdapter extends RecyclerView.Adapter<ResourceAdapter.ResourceViewHolder> {
    private List<Resource> resourceList;
    private Context context;

    public ResourceAdapter(List<Resource> resourceList, Context context) {
        this.resourceList = resourceList;
        this.context = context;
    }

    @Override
    public ResourceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.resource_item, parent, false);
        return new ResourceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ResourceViewHolder holder, int position) {
        Resource resource = resourceList.get(position);
        holder.resourceName.setText(resource.getName());
        holder.resourceValue.setText(resource.getValue());

        // Make the value clickable based on type
        holder.resourceValue.setOnClickListener(v -> {
            if ("phone".equals(resource.getType())) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL); // Using ACTION_DIAL instead of CALL for safety
                callIntent.setData(Uri.parse("tel:" + resource.getValue()));
                context.startActivity(callIntent);
            } else if ("website".equals(resource.getType())) {
                Intent webIntent = new Intent(Intent.ACTION_VIEW);
                webIntent.setData(Uri.parse(resource.getValue()));
                context.startActivity(webIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return resourceList.size();
    }

    public static class ResourceViewHolder extends RecyclerView.ViewHolder {
        TextView resourceName;
        TextView resourceValue;

        public ResourceViewHolder(View itemView) {
            super(itemView);
            resourceName = itemView.findViewById(R.id.resourceName);
            resourceValue = itemView.findViewById(R.id.resourceValue);
        }
    }
}