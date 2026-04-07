package com.example.exp15;

import android.content.Context;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.View;


import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {
    private EditText etDuration;
    private TextView tvTimer;
    private Button btnStartReset;
    private Button btnDisabledAction;
    private CountDownTimer countDownTimer;
    private boolean isTimerRunning;
    private long timeLeftInMillis;
    private long startTimeInMillis;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);


        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v,
                                                                            insets) -> {


            Insets systemBars =


                    insets.getInsets(WindowInsetsCompat.Type.systemBars());


            v.setPadding(systemBars.left, systemBars.top, systemBars.right,


                    systemBars.bottom);
            return insets;
        });


        etDuration = findViewById(R.id.etDuration);
        tvTimer = findViewById(R.id.tvTimer);
        btnStartReset = findViewById(R.id.btnStartReset);
        btnDisabledAction = findViewById(R.id.btnDisabledAction);
        btnStartReset.setOnClickListener(v -> {
            if (isTimerRunning) {
                resetTimer();
            } else {
                startTimer();
            }
        });


        btnDisabledAction.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Action Performed!",


                        Toast.LENGTH_SHORT).show()
        );
    }


    private void startTimer() {
        String input = etDuration.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter seconds",


                    Toast.LENGTH_SHORT).show();


            return;
        }
        long millisInput = Long.parseLong(input) * 1000;
        if (millisInput == 0) {
            Toast.makeText(this, "Please enter a positive number",


                    Toast.LENGTH_SHORT).show();


            return;
        }


        startTimeInMillis = millisInput;
        timeLeftInMillis = startTimeInMillis;
        etDuration.setEnabled(false);
        btnDisabledAction.setEnabled(false);
        btnDisabledAction.setAlpha(0.5f);
// Visual indication of disabled state
        btnStartReset.setText("Reset");
// Hide keyboard
        View view = this.getCurrentFocus();


        if (view != null) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);


            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }


        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateCountDownText();
            }


            @Override
            public void onFinish() {
                isTimerRunning = false;
                tvTimer.setText("Time's up!");
                btnDisabledAction.setEnabled(true);
                btnDisabledAction.setAlpha(1.0f);
                btnStartReset.setText("Start Timer"); // Option to restart
                etDuration.setEnabled(true);
                triggerSoundAndVibration();
            }


        }.start();
        isTimerRunning = true;
    }


    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }


        isTimerRunning = false;
        btnStartReset.setText("Start Timer");
        etDuration.setEnabled(true);
        btnDisabledAction.setEnabled(true);
        btnDisabledAction.setAlpha(1.0f);


// Reset text to initial value or 0
        updateCountDownText(startTimeInMillis);
    }


    private void updateCountDownText() {
        updateCountDownText(timeLeftInMillis);
    }


    private void updateCountDownText(long millis) {
        int seconds = (int) (millis / 1000);
        tvTimer.setText(String.format(Locale.getDefault(), "%d", seconds));


    }


    private void triggerSoundAndVibration() {
// Sound
        ToneGenerator toneGen = new ToneGenerator(AudioManager.STREAM_ALARM,
                100);
        toneGen.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);


// Vibration
        Vibrator vibrator;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            VibratorManager vibratorManager = (VibratorManager)


                    getSystemService(Context.VIBRATOR_MANAGER_SERVICE);
            vibrator = vibratorManager.getDefaultVibrator();
        } else {
            vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        }


        if (vibrator != null && vibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(500,


                        VibrationEffect.DEFAULT_AMPLITUDE));


            } else {
                vibrator.vibrate(500);
            }
        }
    }
}
