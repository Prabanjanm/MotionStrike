package com.example.mobilestrike.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

public class CompassManager implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private Sensor magnetometer;

    private float[] gravity = new float[3];
    private float[] geomagnetic = new float[3];

    public float heading = 0;

    public CompassManager(Context context) {

        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);

        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        magnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

    }

    public void start() {

        sensorManager.registerListener(this,
                accelerometer,
                SensorManager.SENSOR_DELAY_GAME);

        sensorManager.registerListener(this,
                magnetometer,
                SensorManager.SENSOR_DELAY_GAME);

    }

    public void stop() {

        sensorManager.unregisterListener(this);

    }

    @Override
    public void onSensorChanged(SensorEvent event) {

        if(event.sensor.getType()==Sensor.TYPE_ACCELEROMETER){

            gravity = event.values.clone();

        }

        if(event.sensor.getType()==Sensor.TYPE_MAGNETIC_FIELD){

            geomagnetic = event.values.clone();

        }

        float R[] = new float[9];
        float I[] = new float[9];

        if(SensorManager.getRotationMatrix(R,I,gravity,geomagnetic)){

            float orientation[] = new float[3];

            SensorManager.getOrientation(R,orientation);

            heading = (float)Math.toDegrees(orientation[0]);

            if(heading<0){

                heading +=360;

            }

        }

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

}