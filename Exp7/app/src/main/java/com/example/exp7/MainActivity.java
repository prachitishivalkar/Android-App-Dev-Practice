package com.example.exp7;

import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.SeekBar;

import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    // 1. Horizontal Progress (1s update)
    private ProgressBar progressBarHorizontal;
    private Button btnStartTimer;
    private int progress1 = 0;
    private final Handler handler1 = new Handler(Looper.getMainLooper());
    // 2. Circular Indeterminate
    private ProgressBar progressBarCircular;
    private Button btnToggleCircular;
    // 3. File Download Simulation
    private ProgressBar progressBarDownload;
    private TextView tvDownloadStatus;
    private Button btnStartDownload;
    private final Handler handler3 = new Handler(Looper.getMainLooper());
    private int downloadProgress = 0;
    // 4. Dynamic Input
    private SeekBar seekBar;
    private TextView tvSeekBarValue;
    private ProgressBar progressBarDynamic;
    // 5. AsyncTask
    private ProgressBar progressBarAsync;
    private Button btnStartAsyncTask;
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
        initTask1();
        initTask2();
        initTask3();
        initTask4();
        initTask5();
    }
    // 1. Horizontal Progress (1s update)
    private void initTask1() {
        progressBarHorizontal = findViewById(R.id.progressBarHorizontal);
        btnStartTimer = findViewById(R.id.btnStartTimer);
        btnStartTimer.setOnClickListener(v -> {
            progress1 = 0;
            progressBarHorizontal.setProgress(0);
            startTimer1();
        });
    }
    private void startTimer1() {
        new Thread(() -> {
            while (progress1 < 100) {
                progress1 += 10; // Increment by 10%
                if (progress1 > 100) progress1 = 100;
// Update UI on main thread
                handler1.post(() ->

                        progressBarHorizontal.setProgress(progress1));

                try {
                    Thread.sleep(1000); // Wait 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    // 2. Circular Indeterminate
    private void initTask2() {
        progressBarCircular = findViewById(R.id.progressBarCircular);
        btnToggleCircular = findViewById(R.id.btnToggleCircular);
        btnToggleCircular.setOnClickListener(v -> {
            if (progressBarCircular.getVisibility() == View.VISIBLE) {
                progressBarCircular.setVisibility(View.GONE);
            } else {

                progressBarCircular.setVisibility(View.VISIBLE);
            }
        });
    }
    // 3. File Download Simulation (Handler)
    private void initTask3() {
        progressBarDownload = findViewById(R.id.progressBarDownload);
        tvDownloadStatus = findViewById(R.id.tvDownloadStatus);
        btnStartDownload = findViewById(R.id.btnStartDownload);
        btnStartDownload.setOnClickListener(v -> {
            downloadProgress = 0;
            progressBarDownload.setProgress(0);
            tvDownloadStatus.setText("Status: Downloading...");
            startDownloadSimulation();
        });
    }
    private void startDownloadSimulation() {
        new Thread(() -> {
            while (downloadProgress < 100) {
                downloadProgress += 5;
                if (downloadProgress > 100) downloadProgress = 100;
                final int currentProgress = downloadProgress;
                handler3.post(() -> {
                    progressBarDownload.setProgress(currentProgress);
                    if (currentProgress == 100) {
                        tvDownloadStatus.setText("Status: Download Completed");
                    } else {
                        tvDownloadStatus.setText("Status: Downloading... " +

                                currentProgress + "%");
                    }
                });
                try {
                    Thread.sleep(200); // Simulate network delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
    // 4. Dynamic Input
    private void initTask4() {
        seekBar = findViewById(R.id.seekBar);
        tvSeekBarValue = findViewById(R.id.tvSeekBarValue);


                progressBarDynamic = findViewById(R.id.progressBarDynamic);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
        {

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean

                    fromUser) {

                tvSeekBarValue.setText("Value: " + progress);
                progressBarDynamic.setProgress(progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
    // 5. AsyncTask
    private void initTask5() {
        progressBarAsync = findViewById(R.id.progressBarAsync);
        btnStartAsyncTask = findViewById(R.id.btnStartAsyncTask);
        btnStartAsyncTask.setOnClickListener(v -> {
            new DownloadTask().execute();
        });
    }
    @SuppressWarnings("deprecation")
    private class DownloadTask extends AsyncTask<Void, Integer, String> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressBarAsync.setProgress(0);
            Toast.makeText(MainActivity.this, "AsyncTask Started",

                    Toast.LENGTH_SHORT).show();
        }
        @Override
        protected String doInBackground(Void... voids) {
            for (int i = 0; i <= 100; i += 20) {
                publishProgress(i);
                try {
                    Thread.sleep(500); // Simulate work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }


            }
            return "Task Completed";
        }
        @Override
        protected void onProgressUpdate(Integer... values) {
            super.onProgressUpdate(values);
            progressBarAsync.setProgress(values[0]);
        }
        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            Toast.makeText(MainActivity.this, result,

                    Toast.LENGTH_SHORT).show();
        }
    }
}