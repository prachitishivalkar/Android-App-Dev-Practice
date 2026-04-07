package com.example.assignment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ContactFormActivity extends AppCompatActivity {
    private EditText nameEt, phoneEt;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_form);

        dbHelper = new DatabaseHelper(this);
        nameEt = findViewById(R.id.etName);
        phoneEt = findViewById(R.id.etPhone);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String name = nameEt.getText().toString();
            String phone = phoneEt.getText().toString();
            if (!name.isEmpty() && !phone.isEmpty()) {
                dbHelper.addContact(name, phone);
                finish();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
