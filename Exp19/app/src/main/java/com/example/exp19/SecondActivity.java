package com.example.exp19;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;


public class SecondActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        TextView textViewReceived = findViewById(R.id.textViewReceived);


        // Capture the Intent that started this activity
        Intent intent = getIntent();


        // Retrieve the string data using the key "EXTRA_DATA"
        String receivedData = intent.getStringExtra("EXTRA_DATA");


        if (receivedData != null) {
            textViewReceived.setText(receivedData);
        }
    }
}
