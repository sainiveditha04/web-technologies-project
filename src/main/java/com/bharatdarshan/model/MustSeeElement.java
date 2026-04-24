package com.bharatdarshan.model;

public class MustSeeElement {
    private String name;
    private String description;
    private String imageUrl;
    private String searchKeyword;

    public MustSeeElement() {
    }

    public MustSeeElement(String name, String description, String imageUrl, String searchKeyword) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.searchKeyword = searchKeyword;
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

    public String getSearchKeyword() {
        return searchKeyword;
    }

    public void setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
    }
}