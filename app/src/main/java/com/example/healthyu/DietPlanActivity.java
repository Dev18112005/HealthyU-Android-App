package com.example.healthyu;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.app.AlertDialog;
import android.widget.EditText;

public class DietPlanActivity extends AppCompatActivity {

    LinearLayout mealContainer;
    Button btnAddMeal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diet_plan);

        mealContainer = findViewById(R.id.mealContainer);
        btnAddMeal = findViewById(R.id.btnAddMeal);

        btnAddMeal.setOnClickListener(v -> showAddMealDialog());
    }

    private void showAddMealDialog() {
        // Dialog for adding meal
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_meal, null);
        EditText mealTitle = dialogView.findViewById(R.id.etMealTitle);
        EditText mealDesc = dialogView.findViewById(R.id.etMealDesc);

        new AlertDialog.Builder(this)
                .setTitle("Add New Meal")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String title = mealTitle.getText().toString();
                    String desc = mealDesc.getText().toString();
                    if (!title.isEmpty() && !desc.isEmpty()) {
                        addMealCard(title, desc);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void addMealCard(String title, String desc) {
        View mealView = getLayoutInflater().inflate(R.layout.item_meal_card, null);

        TextView tvTitle = mealView.findViewById(R.id.tvMealTitle);
        TextView tvDesc = mealView.findViewById(R.id.tvMealDesc);

        tvTitle.setText(title);
        tvDesc.setText(desc);

        // Delete on long press
        mealView.setOnLongClickListener(v -> {
            mealContainer.removeView(mealView);
            return true;
        });

        mealContainer.addView(mealView);
    }
}
