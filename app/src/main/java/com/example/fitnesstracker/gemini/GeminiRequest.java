package com.example.fitnesstracker.gemini;

import com.google.gson.annotations.SerializedName;

import java.util.Collections;
import java.util.List;

public class GeminiRequest {

    @SerializedName("contents")
    private final List<Content> contents;

    public GeminiRequest(String prompt) {
        this.contents = Collections.singletonList(new Content(prompt));
    }

    public static class Content {

        @SerializedName("parts")
        private final List<Part> parts;

        public Content(String text) {
            this.parts = Collections.singletonList(new Part(text));
        }
    }

    public static class Part {

        @SerializedName("text")
        private final String text;

        public Part(String text) {
            this.text = text;
        }
    }
}
