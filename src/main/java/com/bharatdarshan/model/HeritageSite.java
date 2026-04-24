package com.bharatdarshan.model;

import java.util.List;

public class HeritageSite {
    private String id;
    private String name;
    private String category;
    private String state;
    private String city;
    private String imageUrl;
    private List<String> galleryImages;
    private String shortDesc;
    private String introduction;
    private String historicalBackground;
    private String architecture;
    private String culturalSignificance;
    private List<String> highlights;
    private List<String> facts;
    private String transcript;
    private String transcriptExplanation;
    private String builtBy;
    private String builtYear;
    private String unescoStatus;
    private List<MustSeeElement> mustSeeElements;

    public HeritageSite() {
    }

    // ── Getters & Setters ──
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<String> getGalleryImages() {
        return galleryImages;
    }

    public void setGalleryImages(List<String> galleryImages) {
        this.galleryImages = galleryImages;
    }

    public String getShortDesc() {
        return shortDesc;
    }

    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getHistoricalBackground() {
        return historicalBackground;
    }

    public void setHistoricalBackground(String historicalBackground) {
        this.historicalBackground = historicalBackground;
    }

    public String getArchitecture() {
        return architecture;
    }

    public void setArchitecture(String architecture) {
        this.architecture = architecture;
    }

    public String getCulturalSignificance() {
        return culturalSignificance;
    }

    public void setCulturalSignificance(String culturalSignificance) {
        this.culturalSignificance = culturalSignificance;
    }

    public List<String> getHighlights() {
        return highlights;
    }

    public void setHighlights(List<String> highlights) {
        this.highlights = highlights;
    }

    public List<String> getFacts() {
        return facts;
    }

    public void setFacts(List<String> facts) {
        this.facts = facts;
    }

    public String getTranscript() {
        return transcript;
    }

    public void setTranscript(String transcript) {
        this.transcript = transcript;
    }

    public String getTranscriptExplanation() {
        return transcriptExplanation;
    }

    public void setTranscriptExplanation(String transcriptExplanation) {
        this.transcriptExplanation = transcriptExplanation;
    }

    public String getBuiltBy() {
        return builtBy;
    }

    public void setBuiltBy(String builtBy) {
        this.builtBy = builtBy;
    }

    public String getBuiltYear() {
        return builtYear;
    }

    public void setBuiltYear(String builtYear) {
        this.builtYear = builtYear;
    }

    public String getUnescoStatus() {
        return unescoStatus;
    }

    public void setUnescoStatus(String unescoStatus) {
        this.unescoStatus = unescoStatus;
    }

    public List<MustSeeElement> getMustSeeElements() {
        return mustSeeElements;
    }

    public void setMustSeeElements(List<MustSeeElement> mustSeeElements) {
        this.mustSeeElements = mustSeeElements;
    }
}