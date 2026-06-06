package com.example.fitnesstracker.data.repository;

import android.content.Context;

import com.example.fitnesstracker.data.dao.StepDao;
import com.example.fitnesstracker.data.db.FitnessDatabase;
import com.example.fitnesstracker.data.entity.StepEntry;
import com.example.fitnesstracker.data.model.FitnessSummary;
import com.example.fitnesstracker.util.FitnessCalculator;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StepRepository {

    public interface RepositoryCallback<T> {

        void onResult(T result);
    }

    private final StepDao stepDao;
    private final ExecutorService executorService;

    public StepRepository(Context context) {
        this.stepDao = FitnessDatabase.getInstance(context).stepDao();
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public void insertStepCount(int steps) {
        executorService.execute(() -> stepDao.insert(new StepEntry(steps, System.currentTimeMillis())));
    }

    public void getTotalSteps(RepositoryCallback<Integer> callback) {
        executorService.execute(() -> callback.onResult(stepDao.getTotalSteps()));
    }

    public void getSummary(RepositoryCallback<FitnessSummary> callback) {
        executorService.execute(() -> callback.onResult(FitnessCalculator.buildSummary(stepDao.getTotalSteps())));
    }

    public void getHistory(RepositoryCallback<List<StepEntry>> callback) {
        executorService.execute(() -> callback.onResult(stepDao.getAllEntries()));
    }
}
