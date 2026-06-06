package com.example.fitnesstracker.gemini;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GeminiResponse {

    @SerializedName("candidates")
    private List<Candidate> candidates;

    public String extractText() {
        if (candidates == null || candidates.isEmpty()) {
            return "No AI response available.";
        }
        Candidate candidate = candidates.get(0);
        if (candidate.content == null || candidate.content.parts == null || candidate.content.parts.isEmpty()) {
            return "No AI response available.";
        }
        return candidate.content.parts.get(0).text;
    }

    static class Candidate {

        @SerializedName("content")
        Content content;
    }

    static class Content {

        @SerializedName("parts")
        List<Part> parts;
    }

    static class Part {

        @SerializedName("text")
        String text;
    }
}
