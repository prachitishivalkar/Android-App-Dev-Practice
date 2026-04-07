package com.example.exp6;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    CheckBox cbMusic, cbSports, cbReading;
    RadioButton rbMale, rbFemale;
    RadioGroup radioGroup;
    Button btnShow, btnCount, btnClear;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cbMusic = findViewById(R.id.cbMusic);
        cbSports = findViewById(R.id.cbSports);
        cbReading = findViewById(R.id.cbReading);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        radioGroup = findViewById(R.id.radioGroup);
        btnShow = findViewById(R.id.btnShow);
        btnCount = findViewById(R.id.btnCount);
        btnClear = findViewById(R.id.btnClear);
// 1. Display selected hobbies
        btnShow.setOnClickListener(v -> {
            String hobbies = "";
            if (cbMusic.isChecked()) hobbies += "Music ";
            if (cbSports.isChecked()) hobbies += "Sports ";
            if (cbReading.isChecked()) hobbies += "Reading ";
            Toast.makeText(this, "Selected: " + hobbies,

                    Toast.LENGTH_LONG).show();
        });
// 2. Count selected CheckBoxes
        btnCount.setOnClickListener(v -> {
            int count = 0;
            if (cbMusic.isChecked()) count++;
            if (cbSports.isChecked()) count++;
            if (cbReading.isChecked()) count++;
            Toast.makeText(this, "Selected Count: " + count,

                    Toast.LENGTH_SHORT).show();
        });
// 3. Clear all selections
        btnClear.setOnClickListener(v -> {
            cbMusic.setChecked(false);
            cbSports.setChecked(false);
            cbReading.setChecked(false);
            radioGroup.clearCheck();
            rbMale.setTextColor(Color.BLACK);
            rbFemale.setTextColor(Color.BLACK);
        });
// 4. Change RadioButton text color when selected
        rbMale.setOnClickListener(v -> {
            rbMale.setTextColor(Color.BLUE);
            rbFemale.setTextColor(Color.BLACK);
        });
        rbFemale.setOnClickListener(v -> {
            rbFemale.setTextColor(Color.RED);
            rbMale.setTextColor(Color.BLACK);
        });
    }
}