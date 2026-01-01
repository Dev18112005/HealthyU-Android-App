package com.example.healthyu;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.view.View;

public class BMICalculatorActivity extends AppCompatActivity {
    EditText heightInput, weightInput;
    Button calcBtn;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi_calculator);

        heightInput = findViewById(R.id.heightInput);
        weightInput = findViewById(R.id.weightInput);
        calcBtn = findViewById(R.id.calcBtn);
        resultText = findViewById(R.id.resultText);

        calcBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double height = Double.parseDouble(heightInput.getText().toString()) / 100;
                double weight = Double.parseDouble(weightInput.getText().toString());
                double bmi = weight / (height * height);

                String status;
                if (bmi < 18.5) status = "Underweight";
                else if (bmi < 24.9) status = "Normal";
                else if (bmi < 29.9) status = "Overweight";
                else status = "Obese";

                resultText.setText(String.format("BMI: %.2f (%s)", bmi, status));
            }
        });
    }
}
