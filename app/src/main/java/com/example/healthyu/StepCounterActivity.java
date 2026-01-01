package com.example.healthyu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.TextView;
import android.widget.Toast;

public class StepCounterActivity extends AppCompatActivity implements SensorEventListener {

    private static final int ACTIVITY_RECOGNITION_REQUEST_CODE = 100;

    private SensorManager sensorManager;
    private Sensor stepSensor;
    private TextView stepCount;
    private boolean isSensorPresent = false;
    private int initialSteps = 0;
    private boolean firstReading = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_step_counter);

        stepCount = findViewById(R.id.stepCount);
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        // ✅ Step 1: Check or Request Permission
        checkActivityRecognitionPermission();
    }

    private void checkActivityRecognitionPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACTIVITY_RECOGNITION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACTIVITY_RECOGNITION},
                    ACTIVITY_RECOGNITION_REQUEST_CODE);

        } else {
            // Permission already granted → Setup sensor
            setupStepSensor();
        }
    }

    // ✅ Step 2: Handle permission result
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == ACTIVITY_RECOGNITION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission granted ✅", Toast.LENGTH_SHORT).show();
                setupStepSensor();
            } else {
                Toast.makeText(this,
                        "Permission denied ❌\nPlease enable 'Physical activity' in Settings.",
                        Toast.LENGTH_LONG).show();

                // Open app settings to let user grant manually
                Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        }
    }

    // ✅ Step 3: Setup the step sensor
    private void setupStepSensor() {
        if (sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER) != null) {
            stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
            isSensorPresent = true;
            Toast.makeText(this, "Step sensor ready 🚶‍♂️", Toast.LENGTH_SHORT).show();
        } else {
            stepCount.setText("Step sensor not available 😞");
            Toast.makeText(this, "This device does not support step counting", Toast.LENGTH_LONG).show();
        }
    }

    // ✅ Step 4: Update step count when sensor data changes
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (firstReading) {
            initialSteps = (int) event.values[0];
            firstReading = false;
        }
        int currentSteps = (int) event.values[0] - initialSteps;
        stepCount.setText("👣 Steps: " + currentSteps);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) { }

    // ✅ Step 5: Register/Unregister listener safely
    @Override
    protected void onResume() {
        super.onResume();
        if (isSensorPresent) {
            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isSensorPresent) {
            sensorManager.unregisterListener(this);
        }
    }
}
