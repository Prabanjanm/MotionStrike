package com.example.mobilestrike.model;

public class PlayerState {

    public String playerId;

    public float pitch;

    public float roll;

    public float heading;   // Magnetometer

    public float distance;  // Bluetooth RSSI

    public int health = 100;

    public boolean isFiring = false;
}