package com.example.bmi_calculator;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etWeight, etHeight;
    Spinner spWeightUnit, spHeightUnit;
    Button btnCalculate;
    TextView tvScore, tvCategory, tvError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.editTextWeight);
        etHeight = findViewById(R.id.editTextHeight);

        spWeightUnit = findViewById(R.id.spinnerWeight);
        spHeightUnit = findViewById(R.id.spinnerHeight);

        btnCalculate = findViewById(R.id.btnCalculate);

        tvScore = findViewById(R.id.textViewScore);
        tvCategory = findViewById(R.id.textViewCategory);
        tvError = findViewById(R.id.textViewError);

        // Setup weight dropdown
        ArrayAdapter<CharSequence> weightAdapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.weight_units,
                        android.R.layout.simple_spinner_item
                );

        weightAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spWeightUnit.setAdapter(weightAdapter);

        // Setup weight dropdown
        ArrayAdapter<CharSequence> heightAdapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.height_units,
                        android.R.layout.simple_spinner_item
                );

        heightAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spHeightUnit.setAdapter(heightAdapter);
        // Calculate BMI when button is clicked
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {

        // Get user input
        String weightInput = etWeight.getText().toString().trim();
        String heightInput = etHeight.getText().toString().trim();

        // Check empty fields
        if (weightInput.isEmpty()) {
            etWeight.setError("Please enter your weight");
            tvError.setText("Weight is required");
            return;
        }

        if (heightInput.isEmpty()) {
            etHeight.setError("Please enter your height");
            tvError.setText("Height is required");
            return;
        }

        try {

            // Convert input to numbers
            double weight = Double.parseDouble(weightInput);
            double height = Double.parseDouble(heightInput);

            // Check positive numbers
            if (weight <= 0 || height <= 0) {
                tvError.setText("Weight and height must be greater than zero");
                return;
            }

            // Convert weight into kilograms
            String weightUnit = spWeightUnit.getSelectedItem().toString();

            if (weightUnit.equals("lb")) {
                weight = weight * 0.453592;
            }

            // Convert height into metres
            String heightUnit = spHeightUnit.getSelectedItem().toString();

            switch (heightUnit) {

                case "cm":
                    height = height / 100;
                    break;

                case "m":
                    // Already metres
                    break;

                case "inches":
                    height = height * 0.0254;
                    break;

                case "feet":
                    height = height * 0.3048;
                    break;
            }

            // Validate converted measurements
            if (weight < 1 || weight > 500) {
                tvError.setText(
                        "Weight must be between 1 and 500 kg"
                );
                return;
            }

            if (height < 0.3 || height > 3.0) {
                tvError.setText(
                        "Height must be between 0.3 and 3 metres"
                );
                return;
            }

            // Calculate BMI
            double bmi = weight / (height * height);

            // Display BMI rounded to 2 decimal places
            tvScore.setText("Your BMI Score is: "+String.format("%.2f", bmi));

            // Determine BMI category
            if (bmi < 18.5) {

                tvCategory.setText("Underweight");
                tvCategory.setTextColor(Color.BLUE);

            } else if (bmi < 25.0) {

                tvCategory.setText("Normal weight");
                tvCategory.setTextColor(
                        Color.rgb(22, 163, 74)
                );

            } else if (bmi < 30.0) {

                tvCategory.setText("Overweight");
                tvCategory.setTextColor(
                        Color.rgb(234, 88, 12)
                );

            } else {

                tvCategory.setText("Obesity");
                tvCategory.setTextColor(Color.RED);
            }

            // Clear error message
            tvError.setText("");

        } catch (NumberFormatException e) {

            tvError.setText(
                    "Please enter valid numerical values"
            );

        }
    }
}