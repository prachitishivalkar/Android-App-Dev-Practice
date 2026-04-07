package com.example.exp8;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    private EditText etUsername;
    private EditText etPassword;
    private RadioGroup rgGender;
    private CheckBox cbRememberMe;
    private Button btnLogin;
    private ProgressBar progressBar;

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
// Initialize Views
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        rgGender = findViewById(R.id.rgGender);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);
// Text Watcher for Validation
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,

                                          int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int

                    count) {

                validateInputs();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        };
        etUsername.addTextChangedListener(textWatcher);
        etPassword.addTextChangedListener(textWatcher);
// Login Button Listener
        btnLogin.setOnClickListener(v -> {
            progressBar.setVisibility(View.VISIBLE);
// Get Selected Gender
            int selectedId = rgGender.getCheckedRadioButtonId();
            String gender = "";
            if (selectedId != -1) {

                RadioButton rb = findViewById(selectedId);
                gender = rb.getText().toString();
            } else {
                gender = "Not Selected";
            }
// Check Remember Me
            boolean isRemembered = cbRememberMe.isChecked();
            String message = "Gender: " + gender + "\nRemember Me: " +

                    (isRemembered ? "Yes" : "No");
// Show Toast
            Toast.makeText(MainActivity.this, message,

                    Toast.LENGTH_LONG).show();

// Simulate processing finished after 2 seconds
            v.postDelayed(() -> progressBar.setVisibility(View.GONE), 2000);
        });
    }
    private void validateInputs() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
// Enable login button only if both fields are not empty
        btnLogin.setEnabled(!username.isEmpty() && !password.isEmpty());
    }
}