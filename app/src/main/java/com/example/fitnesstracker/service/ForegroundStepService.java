package com.example.fitnesstracker.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;

import androidx.annotation.Nullable;

import com.example.fitnesstracker.data.model.FitnessSummary;
import com.example.fitnesstracker.data.model.WearSyncPayload;
import com.example.fitnesstracker.data.repository.StepRepository;
import com.example.fitnesstracker.util.Constants;
import com.example.fitnesstracker.wearable.WearSyncManager;

public class ForegroundStepService extends Service {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final StepSimulationEngine simulationEngine = new StepSimulationEngine();
    private Runnable task;
    private StepRepository repository;
    private WearSyncManager wearSyncManager;

    @Override
    public void onCreate() {
        super.onCreate();
        repository = new StepRepository(this);
        wearSyncManager = new WearSyncManager(this);
        NotificationHelper.ensureChannel(this);
        task = new Runnable() {
            @Override
            public void run() {
                int stepChunk = simulationEngine.nextStepChunk();
                String quote = simulationEngine.nextQuote();
                repository.insertStepCount(stepChunk);
                repository.getSummary(summary -> updateNotificationAndWear(summary, quote));
                handler.postDelayed(this, 6000L);
            }
        };
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(
                Constants.FOREGROUND_NOTIFICATION_ID,
                NotificationHelper.createForegroundNotification(this, 0, simulationEngine.nextQuote())
        );
        handler.post(task);
        return START_STICKY;
    }

    private void updateNotificationAndWear(FitnessSummary summary, String quote) {
        startForeground(
                Constants.FOREGROUND_NOTIFICATION_ID,
                NotificationHelper.createForegroundNotification(this, summary.getSteps(), quote)
        );
        wearSyncManager.syncProgress(new WearSyncPayload(
                summary.getSteps(),
                summary.getCalories(),
                summary.getPoints(),
                summary.getProgressPercent(),
                summary.isMilestoneReached()
        ));
    }

    @Override
    public void onDestroy() {
        handler.removeCallbacks(task);
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
