package com.example.fitnesstracker.util;

import com.example.fitnesstracker.data.model.FitnessSummary;

public final class FitnessCalculator {

    private FitnessCalculator() {
    }

    public static double calculateCalories(int steps) {
        return steps * 0.04d;
    }

    public static int calculatePoints(int steps) {
        return steps / 100;
    }

    public static int calculateProgressPercent(int steps) {
        return Math.min(100, (steps * 100) / Constants.DAILY_STEP_GOAL);
    }

    public static boolean isMilestoneReached(int steps) {
        return steps >= Constants.DAILY_STEP_GOAL;
    }

    public static FitnessSummary buildSummary(int steps) {
        return new FitnessSummary(
                steps,
                calculateCalories(steps),
                calculatePoints(steps),
                calculateProgressPercent(steps),
                isMilestoneReached(steps)
        );
    }
}
