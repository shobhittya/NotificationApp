package com.example.notificationdemo;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private NotificationHelper notificationHelper;
    private int notificationId = 1;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    Toast.makeText(this, "Permission granted!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Permission denied.", Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        notificationHelper = new NotificationHelper(this);
        requestNotificationPermission();
        setupButtons();
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

    private void setupButtons() {
        Button btnSimple = findViewById(R.id.btnSimple);
        Button btnBigText = findViewById(R.id.btnBigText);
        Button btnProgress = findViewById(R.id.btnProgress);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnSimple.setOnClickListener(v ->
                notificationHelper.showSimpleNotification(notificationId++,
                        "Simple Notification", "This is a simple notification message.")
        );
        btnBigText.setOnClickListener(v ->
                notificationHelper.showBigTextNotification(notificationId++,
                        "Big Text Notification", "This is a longer notification that expands in the shade.")
        );
        btnProgress.setOnClickListener(v ->
                notificationHelper.showProgressNotification(99)
        );
        btnCancel.setOnClickListener(v -> {
            notificationHelper.cancelNotification(notificationId - 1);
            Toast.makeText(this, "Notification cancelled", Toast.LENGTH_SHORT).show();
        });
    }
}
