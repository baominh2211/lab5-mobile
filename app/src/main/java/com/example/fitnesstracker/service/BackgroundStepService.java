package com.example.fitnesstracker.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;

import androidx.annotation.Nullable;

import com.example.fitnesstracker.data.repository.StepRepository;

public class BackgroundStepService extends Service {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final StepSimulationEngine simulationEngine = new StepSimulationEngine();
    private Runnable task;
    private StepRepository repository;

    @Override
    public void onCreate() {
        super.onCreate();
        repository = new StepRepository(this);
        task = new Runnable() {
            @Override
            public void run() {
                repository.insertStepCount(simulationEngine.nextStepChunk());
                handler.postDelayed(this, 5000L);
            }
        };
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        handler.post(task);
        return START_STICKY;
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
