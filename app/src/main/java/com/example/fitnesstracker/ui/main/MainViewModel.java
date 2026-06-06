package com.example.fitnesstracker.ui.main;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.fitnesstracker.data.model.AchievementBadge;
import com.example.fitnesstracker.data.model.FitnessSummary;
import com.example.fitnesstracker.data.model.GeminiInsight;
import com.example.fitnesstracker.data.model.WearSyncPayload;
import com.example.fitnesstracker.data.repository.StepRepository;
import com.example.fitnesstracker.gemini.GeminiRepository;
import com.example.fitnesstracker.task.CaloriesAsyncTask;
import com.example.fitnesstracker.ui.state.DashboardUiState;
import com.example.fitnesstracker.wearable.WearSyncManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainViewModel extends AndroidViewModel {

    private final MutableLiveData<DashboardUiState> uiState = new MutableLiveData<>(DashboardUiState.initial());
    private final StepRepository stepRepository;
    private final GeminiRepository geminiRepository;
    private final WearSyncManager wearSyncManager;

    public MainViewModel(@NonNull Application application) {
        super(application);
        stepRepository = new StepRepository(application);
        geminiRepository = new GeminiRepository();
        wearSyncManager = new WearSyncManager(application);
    }

    public LiveData<DashboardUiState> getUiState() {
        return uiState;
    }

    public void refreshDashboard() {
        stepRepository.getSummary(this::handleSummaryLoaded);
    }

    private void handleSummaryLoaded(FitnessSummary summary) {
        new CaloriesAsyncTask(result -> {
            geminiRepository.requestSuggestion(summary.getSteps(), result.getCalories(), result.getPoints(), insight -> {
                DashboardUiState nextState = new DashboardUiState(
                        summary.getSteps(),
                        result.getCalories(),
                        result.getPoints(),
                        summary.getProgressPercent(),
                        insight.getWorkoutSuggestion(),
                        insight.getEncouragement(),
                        buildBadges(summary.getSteps())
                );
                wearSyncManager.syncProgress(new WearSyncPayload(
                        nextState.getSteps(),
                        nextState.getCalories(),
                        nextState.getPoints(),
                        nextState.getProgressPercent(),
                        summary.isMilestoneReached()
                ));
                uiState.postValue(nextState);
            });
        }).execute(summary.getSteps());
    }

    private List<AchievementBadge> buildBadges(int steps) {
        List<AchievementBadge> badges = new ArrayList<>();
        badges.add(new AchievementBadge("Bronze Boots", "Reach 2,500 steps", steps >= 2500));
        badges.add(new AchievementBadge("Silver Sprint", "Reach 5,000 steps", steps >= 5000));
        badges.add(new AchievementBadge("Golden Hero", "Reach 10,000 steps", steps >= 10000));
        return badges;
    }

    public String formatCalories(double calories) {
        return String.format(Locale.US, "%.1f kcal", calories);
    }
}
