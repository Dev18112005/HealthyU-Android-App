package com.example.healthyu;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class WaterReminderActivity extends AppCompatActivity {
    Button remindBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water_reminder);

        remindBtn = findViewById(R.id.remindBtn);

        remindBtn.setOnClickListener(v -> {
            Toast.makeText(this, "Drink a glass of water! 💧", Toast.LENGTH_SHORT).show();
        });
    }
}
