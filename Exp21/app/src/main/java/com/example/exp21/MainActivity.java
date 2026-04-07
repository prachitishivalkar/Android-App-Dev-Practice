package com.example.exp21;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {


    private TextView statusText;
    private AudioManager audioManager;
    private NotificationManager notificationManager;
    private AirplaneModeReceiver airplaneModeReceiver;
    private RingerModeReceiver ringerModeReceiver;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        statusText = findViewById(R.id.statusText);
        Button btnSilent = findViewById(R.id.btnSilent);
        Button btnNormal = findViewById(R.id.btnNormal);


        audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);


        btnSilent.setOnClickListener(v -> {
            if (checkNotificationPolicyAccess()) {
                audioManager.setRingerMode(AudioManager.RINGER_MODE_SILENT);
                updateRingerStatus();
            }
        });


        btnNormal.setOnClickListener(v -> {
            if (checkNotificationPolicyAccess()) {
                audioManager.setRingerMode(AudioManager.RINGER_MODE_NORMAL);
                updateRingerStatus();
            }
        });


        airplaneModeReceiver = new AirplaneModeReceiver();
        ringerModeReceiver = new RingerModeReceiver();
        updateRingerStatus();
    }


    private boolean checkNotificationPolicyAccess() {
        if (!notificationManager.isNotificationPolicyAccessGranted()) {
            Intent intent = new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS);
            startActivity(intent);
            Toast.makeText(this, "Please grant Do Not Disturb access to change ringer mode", Toast.LENGTH_LONG).show();
            return false;
        }
        return true;
    }


    private void updateRingerStatus() {
        int mode = audioManager.getRingerMode();
        String status = "Current Ringer Mode: ";
        switch (mode) {
            case AudioManager.RINGER_MODE_SILENT:
                status += "Silent";
                break;
            case AudioManager.RINGER_MODE_VIBRATE:
                status += "Vibrate";
                break;
            case AudioManager.RINGER_MODE_NORMAL:
                status += "Normal (Loud)";
                break;
        }
        statusText.setText(status);
    }


    @Override
    protected void onStart() {
        super.onStart();
        // Register for Airplane Mode changes
        registerReceiver(airplaneModeReceiver, new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED));
        // Register for Ringer Mode changes
        registerReceiver(ringerModeReceiver, new IntentFilter(AudioManager.RINGER_MODE_CHANGED_ACTION));
    }


    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(airplaneModeReceiver);
        unregisterReceiver(ringerModeReceiver);
    }


    private class AirplaneModeReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {
                boolean isEnabled = intent.getBooleanExtra("state", false);
                String msg = "Airplane Mode: " + (isEnabled ? "ON" : "OFF");
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
            }
        }
    }


    private class RingerModeReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (AudioManager.RINGER_MODE_CHANGED_ACTION.equals(intent.getAction())) {
                updateRingerStatus();
            }
        }
    }
}
