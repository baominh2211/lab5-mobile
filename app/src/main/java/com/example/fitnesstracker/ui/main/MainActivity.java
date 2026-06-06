package com.example.fitnesstracker.ui.main;

import android.Manifest;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.fitnesstracker.databinding.ActivityMainBinding;
import com.example.fitnesstracker.service.BackgroundStepService;
import com.example.fitnesstracker.service.BoundStepService;
import com.example.fitnesstracker.service.ForegroundStepService;
import com.example.fitnesstracker.ui.adapter.BadgeAdapter;

public class MainActivity extends AppCompatActivity {

    private static final int NOTIFICATION_PERMISSION_REQUEST_CODE = 100;

    private ActivityMainBinding binding;
    private BadgeAdapter badgeAdapter;
    private MainViewModel viewModel;
    private BoundStepService boundStepService;
    private boolean isBound;

    private final ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            BoundStepService.LocalBinder binder = (BoundStepService.LocalBinder) service;
            boundStepService = binder.getService();
            isBound = true;
            requestBoundSummary();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
            boundStepService = null;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        setupRecyclerView();
        setupListeners();
        observeState();
        ensureNotificationPermission();
        viewModel.refreshDashboard();
    }

    private void setupRecyclerView() {
        badgeAdapter = new BadgeAdapter();
        binding.badgeRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        binding.badgeRecyclerView.setAdapter(badgeAdapter);
    }

    private void setupListeners() {
        binding.startBackgroundButton.setOnClickListener(v
                -> startService(new Intent(this, BackgroundStepService.class)));

        binding.startForegroundButton.setOnClickListener(v
                -> ContextCompat.startForegroundService(this, new Intent(this, ForegroundStepService.class)));

        binding.bindServiceButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, BoundStepService.class);
            bindService(intent, serviceConnection, BIND_AUTO_CREATE);
        });

        binding.refreshButton.setOnClickListener(v -> {
            viewModel.refreshDashboard();
            requestBoundSummary();
        });
    }

    private void observeState() {
        viewModel.getUiState().observe(this, state -> {
            binding.stepsValue.setText(String.valueOf(state.getSteps()));
            binding.caloriesValue.setText(viewModel.formatCalories(state.getCalories()));
            binding.pointsValue.setText(String.valueOf(state.getPoints()));
            binding.progressBar.setProgress(state.getProgressPercent(), true);
            binding.progressLabel.setText(state.getProgressPercent() + "% quest complete");
            binding.suggestionValue.setText(state.getWorkoutSuggestion());
            binding.encouragementValue.setText(state.getEncouragement());
            badgeAdapter.submitList(state.getBadges());
            binding.achievementBanner.setText(state.getProgressPercent() >= 100
                    ? "Legendary badge unlocked: 10,000-step champion"
                    : "Next quest: walk toward the 10,000-step golden badge");
        });
    }

    private void requestBoundSummary() {
        if (isBound && boundStepService != null) {
            boundStepService.requestSummary(summary -> runOnUiThread(() -> {
                binding.boundServiceValue.setText(summary.getSteps() + " steps / " + summary.getPoints() + " points");
                viewModel.refreshDashboard();
            }));
        }
    }

    private void ensureNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    NOTIFICATION_PERMISSION_REQUEST_CODE
            );
        }
    }

    @Override
    protected void onDestroy() {
        if (isBound) {
            unbindService(serviceConnection);
            isBound = false;
        }
        super.onDestroy();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
