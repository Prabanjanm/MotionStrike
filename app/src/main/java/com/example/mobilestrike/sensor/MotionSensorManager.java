package com.example.mobilestrike.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

public class MotionSensorManager implements SensorEventListener {

    private final SensorManager sensorManager;
    private final Sensor rotationSensor;

    private final float[] rotationMatrix = new float[9];
    private final float[] orientation = new float[3];

    public float pitch = 0;
    public float roll = 0;
    public float yaw = 0;

    public MotionSensorManager(Context context){

        sensorManager =
                (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);

        rotationSensor =
                sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR);

    }

    public void start(){

        sensorManager.registerListener(
                this,
                rotationSensor,
                SensorManager.SENSOR_DELAY_GAME);

    }

    public void stop(){

        sensorManager.unregisterListener(this);

    }

    @Override
    public void onSensorChanged(SensorEvent event) {

        SensorManager.getRotationMatrixFromVector(
                rotationMatrix,
                event.values);

        SensorManager.getOrientation(
                rotationMatrix,
                orientation);

        yaw =
                (float)Math.toDegrees(orientation[0]);

        pitch =
                (float)Math.toDegrees(orientation[1]);

        roll =
                (float)Math.toDegrees(orientation[2]);

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

}