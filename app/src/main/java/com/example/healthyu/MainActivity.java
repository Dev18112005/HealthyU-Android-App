package com.example.healthyu;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    Button bmiBtn, waterBtn, aboutBtn, stepBtn, dietBtn, tipsBtn, profileBtn, nearbyBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        bmiBtn = findViewById(R.id.bmiBtn);
        waterBtn = findViewById(R.id.waterBtn);
        aboutBtn = findViewById(R.id.aboutBtn);
        stepBtn = findViewById(R.id.stepBtn);
        dietBtn = findViewById(R.id.dietBtn);
        tipsBtn = findViewById(R.id.tipsBtn);
        profileBtn = findViewById(R.id.profileBtn);
        nearbyBtn = findViewById(R.id.nearbyBtn); // 🏥 new button for Nearby Hospitals

        // Button Click Listeners
        bmiBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BMICalculatorActivity.class)));

        waterBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, WaterReminderActivity.class)));

        stepBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, StepCounterActivity.class)));

        dietBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DietPlanActivity.class)));

        tipsBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HealthTipsActivity.class)));

        profileBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ProfileActivity.class)));

        aboutBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AboutActivity.class)));

        // 🏥 Nearby Hospitals Feature
        nearbyBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, NearbyHospitalsActivity.class)));
    }
}
