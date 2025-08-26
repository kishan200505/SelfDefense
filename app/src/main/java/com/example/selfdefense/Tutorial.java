package com.example.selfdefense;

public class Tutorial {
    private String title;
    private String description;
    private String imageUrl; // Local drawable resource ID as a string
    private String videoUrl; // YouTube URL

    public Tutorial(String title, String description, String imageUrl, String videoUrl) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getVideoUrl() {
        return videoUrl;
    }
}