package com.example.firebase_connectivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    // UI Elements
    TextInputEditText etName, etStatus;
    MaterialButton btnPush;
    TextView tvLiveFeed;

    // Firebase Database Reference
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI elements
        etName = findViewById(R.id.etName);
        etStatus = findViewById(R.id.etStatus);
        btnPush = findViewById(R.id.btnPush);
        tvLiveFeed = findViewById(R.id.tvLiveFeed);

        // Initialize Firebase pointing to a node named "employees"
        databaseReference = FirebaseDatabase.getInstance().getReference("employees");

        // --- BUTTON LOGIC: SEND DATA TO CLOUD ---
        btnPush.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String status = etStatus.getText().toString().trim();

                if (name.isEmpty() || status.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Fill all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Create a unique ID for this new status post
                String uniqueId = databaseReference.push().getKey();

                // Create the User object
                User newUser = new User(name, status);

                // Save it to Firebase
                if (uniqueId != null) {
                    databaseReference.child(uniqueId).setValue(newUser);
                    Toast.makeText(MainActivity.this, "Status Broadcasted!", Toast.LENGTH_SHORT).show();
                    etStatus.setText(""); // Clear the text box so you can type a new status
                }
            }
        });

        // --- REAL-TIME FEED LOGIC: READ DATA FROM CLOUD ---
        // addValueEventListener automatically triggers every time data is added/changed in the database
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                StringBuilder feedBuilder = new StringBuilder();

                // Loop through every single entry in the database
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    User user = dataSnapshot.getValue(User.class);
                    if (user != null) {
                        feedBuilder.append("👤 ").append(user.name)
                                .append("\nStatus: ").append(user.status)
                                .append("\n\n");
                    }
                }

                if (feedBuilder.length() == 0) {
                    tvLiveFeed.setText("No active statuses yet.");
                } else {
                    // Update the UI with the live data
                    tvLiveFeed.setText(feedBuilder.toString());
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}