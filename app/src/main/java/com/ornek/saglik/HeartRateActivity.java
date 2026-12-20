package com.ornek.saglik;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

public class HeartRateActivity extends Activity {

    private SensorManager sensorManager;
    private TextView bpmView;

    private final SensorEventListener heartListener = new SensorEventListener() {
        @Override
        public void onSensorChanged(SensorEvent event) {
            bpmView.setText(String.valueOf((int) event.values[0]) + " bpm");
        }

        @Override
        public void onAccuracyChanged(Sensor sensor, int accuracy) { }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bpmView = new TextView(this);
        setContentView(bpmView);
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        Sensor heart = sensorManager.getDefaultSensor(Sensor.TYPE_HEART_RATE);
        sensorManager.registerListener(heartListener, heart, SensorManager.SENSOR_DELAY_NORMAL);
    }
}
