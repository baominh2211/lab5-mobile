package com.example.fitnesstracker.data.model;

public class GeminiInsight {

    private final String workoutSuggestion;
    private final String encouragement;

    public GeminiInsight(String workoutSuggestion, String encouragement) {
        this.workoutSuggestion = workoutSuggestion;
        this.encouragement = encouragement;
    }

    public String getWorkoutSuggestion() {
        return workoutSuggestion;
    }

    public String getEncouragement() {
        return encouragement;
    }
}
