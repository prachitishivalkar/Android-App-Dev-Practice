package com.example.exp4;

import android.os.Bundle;

import android.view.View;

import android.widget.Button;

import android.widget.EditText;

import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editName;

    TextView txtResult;

    Button btnShow;

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);

        txtResult = findViewById(R.id.txtResult);

        btnShow = findViewById(R.id.btnShow);

        btnShow.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View v) {

                String name = editName.getText().toString();

// Display greeting

                txtResult.setText("Hello, " + name + "!");

            }

        });

    }

}