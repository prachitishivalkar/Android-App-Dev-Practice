package com.example.exp14;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {


    private Spinner spinnerConversionType;
    private RadioGroup radioGroupDirection;
    private RadioButton radioOption1, radioOption2;
    private EditText editTextInput;
    private Button buttonConvert;
    private TextView textViewResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        spinnerConversionType = findViewById(R.id.spinner_conversion_type);
        radioGroupDirection = findViewById(R.id.radio_group_direction);
        radioOption1 = findViewById(R.id.radio_option1);
        radioOption2 = findViewById(R.id.radio_option2);
        editTextInput = findViewById(R.id.edit_text_input);
        buttonConvert = findViewById(R.id.button_convert);
        textViewResult = findViewById(R.id.text_view_result);
        setupSpinner();
        buttonConvert.setOnClickListener(v -> performConversion());
    }
    private void setupSpinner() {


        String[] conversionTypes = {"Temperature", "Currency", "Volume"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, conversionTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerConversionType.setAdapter(adapter);
        spinnerConversionType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {


            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateUIForSelection(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
    private void updateUIForSelection(int position) {


        textViewResult.setText("");
        editTextInput.setText("");
        editTextInput.setError(null);
        switch (position) {
            case 0: // Temperature
                radioOption1.setText("Celsius to Fahrenheit");
                radioOption2.setText("Fahrenheit to Celsius");
                editTextInput.setHint("Enter Temperature");
                break;
            case 1: // Currency
                radioOption1.setText("USD to EUR");
                radioOption2.setText("EUR to USD");
                editTextInput.setHint("Enter Amount");
                break;
            case 2: // Volume
                radioOption1.setText("Liters to Gallons");
                radioOption2.setText("Gallons to Liters");
                editTextInput.setHint("Enter Volume");
                break;
        }
        radioOption1.setChecked(true);
    }
    private void performConversion() {
        String inputStr = editTextInput.getText().toString();
        if (TextUtils.isEmpty(inputStr)) {
            editTextInput.setError("Please enter a value");
            return;
        }
        double input;
        try {
            input = Double.parseDouble(inputStr);
        } catch (NumberFormatException e) {
            editTextInput.setError("Invalid number");
            return;
        }
        int selectedTypeIndex = spinnerConversionType.getSelectedItemPosition();
        boolean isOption1 = radioOption1.isChecked();
        double result = 0;
        String unit = "";
        switch (selectedTypeIndex) {
            case 0: // Temperature
                if (isOption1) {
                    result = (input * 9 / 5) + 32;
                    unit = "°F";
                } else {
                    result = (input - 32) * 5 / 9;
                    unit = "°C";
                }
                break;
            case 1: // Currency
                double exchangeRate = 0.92;
                if (isOption1) {
                    result = input * exchangeRate;
                    unit = "EUR";
                } else {
                    result = input / exchangeRate;
                    unit = "USD";
                }
                break;
            case 2: // Volume
                double litersPerGallon = 3.78541;
                if (isOption1) {
                    result = input / litersPerGallon;
                    unit = "Gallons";
                } else {
                    result = input * litersPerGallon;
                    unit = "Liters";
                }
                break;
        }
        textViewResult.setText(String.format("Result: %.2f %s", result, unit));
    }
}
