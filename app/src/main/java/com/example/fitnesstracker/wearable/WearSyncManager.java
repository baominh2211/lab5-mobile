package com.example.fitnesstracker.wearable;

import android.content.Context;
import android.util.Log;

import com.example.fitnesstracker.data.model.WearSyncPayload;
import com.example.fitnesstracker.util.Constants;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.PutDataMapRequest;
import com.google.android.gms.wearable.Wearable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WearSyncManager {

    private static final String TAG = "WearSyncManager";

    private final DataClient dataClient;
    private final ExecutorService executorService;

    public WearSyncManager(Context context) {
        this.dataClient = Wearable.getDataClient(context.getApplicationContext());
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public void syncProgress(WearSyncPayload payload) {
        executorService.execute(() -> {
            try {
                PutDataMapRequest request = PutDataMapRequest.create(Constants.WEAR_PATH);
                request.getDataMap().putInt("steps", payload.getSteps());
                request.getDataMap().putDouble("calories", payload.getCalories());
                request.getDataMap().putInt("points", payload.getPoints());
                request.getDataMap().putInt("progressPercent", payload.getProgressPercent());
                request.getDataMap().putBoolean("milestoneReached", payload.isMilestoneReached());
                request.getDataMap().putLong("updatedAt", System.currentTimeMillis());
                Tasks.await(dataClient.putDataItem(request.asPutDataRequest().setUrgent()));
            } catch (Exception exception) {
                Log.e(TAG, "Wear sync failed", exception);
            }
        });
    }
}
