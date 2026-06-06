package com.example.fitnesstracker.service;

import java.util.Random;

public class StepSimulationEngine {

    private final Random random = new Random();

    public int nextStepChunk() {
        return 150 + random.nextInt(250);
    }

    public String nextQuote() {
        String[] quotes = {
            "One more quest lap.",
            "Victory grows with every step.",
            "The 10k badge is within reach.",
            "Heroes walk before they run."
        };
        return quotes[random.nextInt(quotes.length)];
    }
}
