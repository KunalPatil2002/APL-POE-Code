package com.example.a19notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class MainActivity extends AppCompatActivity {

    Button btnNotify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnNotify = findViewById(R.id.btnNotify);

        // Create Channel
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            "MyChannel",
                            "My Notification",
                            NotificationManager.IMPORTANCE_HIGH);

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }

        btnNotify.setOnClickListener(v -> {

            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(
                            MainActivity.this,
                            "MyChannel")

                            .setSmallIcon(android.R.drawable.ic_dialog_info)
                            .setContentTitle("Notification")
                            .setContentText("Hello User")
                            .setAutoCancel(true);

            NotificationManagerCompat.from(MainActivity.this)
                    .notify(1, builder.build());
        });
    }
}