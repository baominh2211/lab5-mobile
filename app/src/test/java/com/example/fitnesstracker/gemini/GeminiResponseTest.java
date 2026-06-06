package com.example.fitnesstracker.gemini;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.lang.reflect.Field;
import java.util.Collections;

public class GeminiResponseTest {

    @Test
    public void extractText_returnsFallbackWhenCandidatesMissing() {
        GeminiResponse response = new GeminiResponse();

        assertEquals("No AI response available.", response.extractText());
    }

    @Test
    public void extractText_returnsFirstCandidateText() throws Exception {
        GeminiResponse response = new GeminiResponse();
        GeminiResponse.Candidate candidate = new GeminiResponse.Candidate();
        GeminiResponse.Content content = new GeminiResponse.Content();
        GeminiResponse.Part part = new GeminiResponse.Part();

        Field textField = GeminiResponse.Part.class.getDeclaredField("text");
        textField.setAccessible(true);
        textField.set(part, "Train with a 20-minute jog.");

        Field partsField = GeminiResponse.Content.class.getDeclaredField("parts");
        partsField.setAccessible(true);
        partsField.set(content, Collections.singletonList(part));

        Field contentField = GeminiResponse.Candidate.class.getDeclaredField("content");
        contentField.setAccessible(true);
        contentField.set(candidate, content);

        Field candidatesField = GeminiResponse.class.getDeclaredField("candidates");
        candidatesField.setAccessible(true);
        candidatesField.set(response, Collections.singletonList(candidate));

        assertEquals("Train with a 20-minute jog.", response.extractText());
    }
}
