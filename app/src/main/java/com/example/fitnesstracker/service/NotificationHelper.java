package com.example.fitnesstracker.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.core.app.NotificationCompat;

import com.example.fitnesstracker.R;
import com.example.fitnesstracker.util.Constants;

public class NotificationHelper {

    public static void ensureChannel(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    Constants.FOREGROUND_CHANNEL_ID,
                    "Fitness Quest Progress",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    public static Notification createForegroundNotification(Context context, int steps, String quote) {
        return new NotificationCompat.Builder(context, Constants.FOREGROUND_CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("Fitness Quest is active")
                .setContentText(steps + " steps • " + quote)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(steps + " steps • " + quote))
                .setOngoing(true)
                .build();
    }
}
