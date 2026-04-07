package com.example.exp16;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Calendar;


public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars =
                    insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom);
            return insets;
        });


        TextView tvSelectedDate = findViewById(R.id.tvSelectedDate);
        Button btnPickDate = findViewById(R.id.btnPickDate);
        btnPickDate.setOnClickListener(v -> {


            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);


            DatePickerDialog datePickerDialog = new DatePickerDialog(


                    MainActivity.this,
                    new DatePickerDialog.OnDateSetListener() {


                        @Override
                        public void onDateSet(
                                DatePicker view,
                                int year,
                                int monthOfYear,
                                int dayOfMonth) {
                            String selectedDate =
                                    dayOfMonth + "/" +
                                            (monthOfYear + 1) + "/" + year;
                            tvSelectedDate.setText(
                                    "Selected Date: " + selectedDate
                            );
                        }
                    },
                    year, month, day);

            datePickerDialog.getDatePicker().setMinDate(
                    System.currentTimeMillis() - 1000
            );
            datePickerDialog.show();
        });
    }
}
