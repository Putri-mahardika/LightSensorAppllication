package com.mobappdev.lightsesnsorapplicaction;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor brightness;
    private TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // set default night mode
        AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
        );

        text = findViewById(R.id.tv_text);

        // set up the sensor
        setUpSensor();
    }

    // Declared setUpSensor function
    private void setUpSensor() {
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        brightness = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);

        if (brightness == null) {
            text.setText("Light sensor is not available on this device.");
        }
    }

    // called when the sensor value changes
    // these are two methods from sensorEventListener Interface
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_LIGHT) {
            float light1 = event.values[0];

            text.setText("Sensor: " + light1 + "\n" + brightness(light1));
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // no return need
    }

    // display a message based on the light intensity
    // created a function to show messages according to the brightness
    private String brightness(float brightness) {
        int value = (int) brightness;

        if (value == 0) {
            return "Pitch black";
        } else if (value >= 1 && value <= 10) {
            return "Dark";
        } else if (value >= 11 && value <= 50) {
            return "Grey";
        } else if (value >= 51 && value <= 5000) {
            return "Normal";
        } else if (value >= 5001 && value <= 25000) {
            return "Incredibly bright";
        } else {
            return "This light will blind you";
        }
    }

    // register the sensor listener when the app resumes
    @Override
    protected void onResume() {
        super.onResume();

        if (sensorManager != null && brightness != null) {
            sensorManager.registerListener(
                    this,
                    brightness,
                    SensorManager.SENSOR_DELAY_NORMAL
            );
        }
    }

    // unregister the listener when the app pauses
    @Override
    protected void onPause() {
        super.onPause();

        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }
}