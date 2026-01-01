package com.example.healthyu;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.SharedPreferences;

public class ProfileActivity extends AppCompatActivity {
    EditText nameInput, ageInput, heightInput, weightInput;
    Button saveBtn;
    TextView profileInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        nameInput = findViewById(R.id.nameInput);
        ageInput = findViewById(R.id.ageInput);
        heightInput = findViewById(R.id.heightInput);
        weightInput = findViewById(R.id.weightInput);
        saveBtn = findViewById(R.id.saveBtn);
        profileInfo = findViewById(R.id.profileInfo);

        SharedPreferences prefs = getSharedPreferences("UserProfile", MODE_PRIVATE);

        // ✅ Load old data safely
        String name = prefs.getString("name", "");
        int age = prefs.getInt("age", 0);
        int height = prefs.getInt("height", 0);
        int weight = prefs.getInt("weight", 0);

        // ✅ Pre-fill fields if data exists
        nameInput.setText(name);
        if (age != 0) ageInput.setText(String.valueOf(age));
        if (height != 0) heightInput.setText(String.valueOf(height));
        if (weight != 0) weightInput.setText(String.valueOf(weight));

        if (!name.isEmpty()) {
            profileInfo.setText("Name: " + name +
                    "\nAge: " + age +
                    "\nHeight: " + height + " cm" +
                    "\nWeight: " + weight + " kg");
        }

        saveBtn.setOnClickListener(v -> {
            String nameText = nameInput.getText().toString().trim();
            String ageText = ageInput.getText().toString().trim();
            String heightText = heightInput.getText().toString().trim();
            String weightText = weightInput.getText().toString().trim();

            // ✅ Validation: prevent empty or invalid input
            if (nameText.isEmpty() || ageText.isEmpty() ||
                    heightText.isEmpty() || weightText.isEmpty()) {
                Toast.makeText(this, "⚠️ Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int ageVal = Integer.parseInt(ageText);
                int heightVal = Integer.parseInt(heightText);
                int weightVal = Integer.parseInt(weightText);

                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("name", nameText);
                editor.putInt("age", ageVal);
                editor.putInt("height", heightVal);
                editor.putInt("weight", weightVal);
                editor.apply();

                // ✅ Update info instantly
                profileInfo.setText("Name: " + nameText + "\nAge: " + ageVal + "\nHeight: " + heightVal + " cm" + "\nWeight: " + weightVal + " kg");

                Toast.makeText(this, "✅ Profile Saved Successfully!", Toast.LENGTH_SHORT).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "❌ Please enter valid numbers", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
