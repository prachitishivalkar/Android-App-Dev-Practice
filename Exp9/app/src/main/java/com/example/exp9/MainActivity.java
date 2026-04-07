package com.example.exp9;

import android.os.Bundle;

import android.view.LayoutInflater;

import android.view.View;

import android.widget.Button;

import android.widget.CheckBox;

import android.widget.RadioButton;

import android.widget.RadioGroup;

import android.widget.TextView;

import android.widget.Toast;


import androidx.activity.EdgeToEdge;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;

import androidx.core.view.ViewCompat;

import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgGender;

    private CheckBox cbTerms;

    private Button btnRegister;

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

        rgGender = findViewById(R.id.rgGender);

        cbTerms = findViewById(R.id.cbTerms);

        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            if (!cbTerms.isChecked()) {

                Toast.makeText(MainActivity.this, "Please accept Terms and Conditions", Toast.LENGTH_SHORT).show();

                return;


            }

            int selectedGenderId = rgGender.getCheckedRadioButtonId();

            if (selectedGenderId == -1) {

                Toast.makeText(MainActivity.this, "Please select a gender",

                        Toast.LENGTH_SHORT).show();

                return;

            }

            RadioButton selectedGender = findViewById(selectedGenderId);

            String genderText = selectedGender.getText().toString();

            showCustomToast("Selected Gender: " + genderText);

        });

    }

    private void showCustomToast(String message) {

        LayoutInflater inflater = getLayoutInflater();

        View layout = inflater.inflate(R.layout.custom_toast, null);

        TextView text = layout.findViewById(R.id.tvToastMessage);

        text.setText(message);

        Toast toast = new Toast(getApplicationContext());

        toast.setDuration(Toast.LENGTH_LONG);

        toast.setView(layout);

        toast.show();

    }

}