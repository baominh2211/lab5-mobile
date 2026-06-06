package com.example.fitnesstracker.data.model;

public class AchievementBadge {

    private final String title;
    private final String description;
    private final boolean unlocked;

    public AchievementBadge(String title, String description, boolean unlocked) {
        this.title = title;
        this.description = description;
        this.unlocked = unlocked;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isUnlocked() {
        return unlocked;
    }
}
