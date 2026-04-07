package com.example.exp5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    Button btnClick;
    ToggleButton toggleBtn;
    ImageButton imageBtn;
    TextView txtMessage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
                btnClick = findViewById(R.id.btnClick);
        toggleBtn = findViewById(R.id.toggleBtn);
        imageBtn = findViewById(R.id.imageBtn);
        txtMessage = findViewById(R.id.txtMessage);
// 1. Button click message
        btnClick.setOnClickListener(v ->
                txtMessage.setText("Button Clicked!")
        );
// 3. Change TextView based on Toggle
        toggleBtn.setOnClickListener(v -> {
            if (toggleBtn.isChecked()) {
                txtMessage.setText("Toggle is ON");
            } else {
                txtMessage.setText("Toggle is OFF");
            }
        });
// 4. ImageButton interaction
        imageBtn.setOnClickListener(v ->
                Toast.makeText(MainActivity.this,
                        "Image Button Pressed",
                        Toast.LENGTH_SHORT).show()

        );
    }
}