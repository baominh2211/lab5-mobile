package com.example.fitnesstracker.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.fitnesstracker.data.model.FitnessSummary;

import org.junit.Test;

public class FitnessCalculatorTest {

    @Test
    public void calculateCalories_returnsExpectedValue() {
        assertEquals(400.0d, FitnessCalculator.calculateCalories(10000), 0.001d);
    }

    @Test
    public void calculatePoints_returnsExpectedValue() {
        assertEquals(100, FitnessCalculator.calculatePoints(10000));
    }

    @Test
    public void calculateProgressPercent_capsAtOneHundred() {
        assertEquals(100, FitnessCalculator.calculateProgressPercent(15000));
    }

    @Test
    public void buildSummary_marksMilestoneAtDailyGoal() {
        FitnessSummary summary = FitnessCalculator.buildSummary(10000);

        assertEquals(10000, summary.getSteps());
        assertEquals(400.0d, summary.getCalories(), 0.001d);
        assertEquals(100, summary.getPoints());
        assertEquals(100, summary.getProgressPercent());
        assertTrue(summary.isMilestoneReached());
    }

    @Test
    public void buildSummary_keepsMilestoneLockedBelowDailyGoal() {
        assertFalse(FitnessCalculator.buildSummary(9000).isMilestoneReached());
    }
}
