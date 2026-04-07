package com.example.exp19;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.EdgeToEdge;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {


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


// 1. Open Website
        Button buttonOpenWebsite = findViewById(R.id.button_open_website);


        buttonOpenWebsite.setOnClickListener(v -> {
            String url = "https://www.google.com";
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });


// 2. Open Dialer
        Button buttonOpenDialer = findViewById(R.id.button_open_dialer);


        buttonOpenDialer.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:1234567890"));
            startActivity(intent);
        });


// 3. Pass data to another Activity
        Button buttonPassData = findViewById(R.id.button_pass_data);


        buttonPassData.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    SecondActivity.class);


            intent.putExtra("EXTRA_DATA", "Hello from MainActivity!");
            startActivity(intent);
        });
    }
}
