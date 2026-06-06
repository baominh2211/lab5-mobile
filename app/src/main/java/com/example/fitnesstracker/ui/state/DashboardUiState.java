package com.example.fitnesstracker.ui.state;

import com.example.fitnesstracker.data.model.AchievementBadge;

import java.util.Collections;
import java.util.List;

public class DashboardUiState {

    private final int steps;
    private final double calories;
    private final int points;
    private final int progressPercent;
    private final String workoutSuggestion;
    private final String encouragement;
    private final List<AchievementBadge> badges;

    public DashboardUiState(int steps,
            double calories,
            int points,
            int progressPercent,
            String workoutSuggestion,
            String encouragement,
            List<AchievementBadge> badges) {
        this.steps = steps;
        this.calories = calories;
        this.points = points;
        this.progressPercent = progressPercent;
        this.workoutSuggestion = workoutSuggestion;
        this.encouragement = encouragement;
        this.badges = badges;
    }

    public static DashboardUiState initial() {
        return new DashboardUiState(0, 0.0d, 0, 0,
                "AI quest coach is waiting for your progress.",
                "Start your first adventure walk.",
                Collections.emptyList());
    }

    public int getSteps() {
        return steps;
    }

    public double getCalories() {
        return calories;
    }

    public int getPoints() {
        return points;
    }

    public int getProgressPercent() {
        return progressPercent;
    }

    public String getWorkoutSuggestion() {
        return workoutSuggestion;
    }

    public String getEncouragement() {
        return encouragement;
    }

    public List<AchievementBadge> getBadges() {
        return badges;
    }
}
