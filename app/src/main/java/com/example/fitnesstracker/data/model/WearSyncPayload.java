package com.example.fitnesstracker.data.model;

public class WearSyncPayload {

    private final int steps;
    private final double calories;
    private final int points;
    private final int progressPercent;
    private final boolean milestoneReached;

    public WearSyncPayload(int steps, double calories, int points, int progressPercent, boolean milestoneReached) {
        this.steps = steps;
        this.calories = calories;
        this.points = points;
        this.progressPercent = progressPercent;
        this.milestoneReached = milestoneReached;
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

    public boolean isMilestoneReached() {
        return milestoneReached;
    }
}
