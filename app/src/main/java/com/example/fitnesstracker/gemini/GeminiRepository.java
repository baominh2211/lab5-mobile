package com.example.fitnesstracker.gemini;

import com.example.fitnesstracker.BuildConfig;
import com.example.fitnesstracker.data.model.GeminiInsight;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class GeminiRepository {

    public interface GeminiCallback {

        void onResult(GeminiInsight insight);
    }

    private final GeminiApiService apiService;

    public GeminiRepository() {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);

        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BuildConfig.GEMINI_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(GeminiApiService.class);
    }

    public void requestSuggestion(int steps, double calories, int points, GeminiCallback callback) {
        if (BuildConfig.GEMINI_API_KEY.isEmpty()) {
            callback.onResult(new GeminiInsight(
                    "Set GEMINI_API_KEY in the Gradle build config to enable AI workout suggestions.",
                    "Quest guide offline: keep moving toward your next milestone."
            ));
            return;
        }

        String prompt = "You are a fitness quest coach. For " + steps + " steps, "
                + calories + " calories, and " + points + " points, provide two short lines: "
                + "1) workout suggestion 2) encouragement.";

        apiService.generateSuggestion(BuildConfig.GEMINI_API_KEY, new GeminiRequest(prompt))
                .enqueue(new Callback<GeminiResponse>() {
                    @Override
                    public void onResponse(Call<GeminiResponse> call, Response<GeminiResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            String text = response.body().extractText();
                            callback.onResult(new GeminiInsight(text, text));
                        } else {
                            callback.onResult(new GeminiInsight(
                                    "AI workout suggestion is temporarily unavailable.",
                                    "Keep the quest alive with another short walk."
                            ));
                        }
                    }

                    @Override
                    public void onFailure(Call<GeminiResponse> call, Throwable throwable) {
                        callback.onResult(new GeminiInsight(
                                "Failed to fetch AI workout suggestion.",
                                throwable.getMessage() == null
                                ? "Keep going, hero."
                                : throwable.getMessage()
                        ));
                    }
                });
    }
}
