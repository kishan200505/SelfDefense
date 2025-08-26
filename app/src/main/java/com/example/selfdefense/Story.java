package com.example.selfdefense;

public class Story {
    private String storyText;
    private String imageUrl;

    public Story(String storyText, String imageUrl) {
        this.storyText = storyText;
        this.imageUrl = imageUrl;
    }

    public String getStoryText() {
        return storyText;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}