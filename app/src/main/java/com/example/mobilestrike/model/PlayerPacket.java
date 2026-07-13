package com.example.mobilestrike.model;

public class PlayerPacket {

    public String playerId;
    public long fireTime;
    public String targetId;
    public String range = "OUT OF RANGE";
    public int damage;
    public int rssi = -100;
    public String action;
    public float pitch;
    public float yaw;
    public float roll;
    public float heading;

    // Future BLE position
    public float x;
    public float y;
    public float distance;

    public int health = 100;

    public boolean fire = false;

    public long timestamp = System.currentTimeMillis();

}