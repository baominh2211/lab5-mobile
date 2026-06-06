package com.example.fitnesstracker.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

import androidx.annotation.Nullable;

import com.example.fitnesstracker.data.model.FitnessSummary;
import com.example.fitnesstracker.data.repository.StepRepository;

public class BoundStepService extends Service {

    public interface SummaryCallback {

        void onSummaryReady(FitnessSummary summary);
    }

    private final LocalBinder binder = new LocalBinder();
    private StepRepository stepRepository;

    @Override
    public void onCreate() {
        super.onCreate();
        stepRepository = new StepRepository(this);
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    public void requestSummary(SummaryCallback callback) {
        stepRepository.getSummary(callback::onSummaryReady);
    }

    public class LocalBinder extends Binder {

        public BoundStepService getService() {
            return BoundStepService.this;
        }
    }
}
