package com.bharatdarshan.model;

public class HeritageCategory {
    private String id;
    private String name;
    private String description;
    private String imageUrl;
    private String emoji;
    private int siteCount;

    public HeritageCategory() {
    }

    public HeritageCategory(String id, String name, String description,
            String imageUrl, String emoji, int siteCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.emoji = emoji;
        this.siteCount = siteCount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // Both getEmoji() AND getIcon() — so both DataStore and JSPs work
    public String getEmoji() {
        return emoji;
    }

    public String getIcon() {
        return emoji;
    }

    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }

    // Both getSiteCount() AND getCount() — so both DataStore and JSPs work
    public int getSiteCount() {
        return siteCount;
    }

    public int getCount() {
        return siteCount;
    }

    public void setSiteCount(int siteCount) {
        this.siteCount = siteCount;
    }
}