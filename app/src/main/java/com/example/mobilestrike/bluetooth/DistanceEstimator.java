package com.example.mobilestrike.bluetooth;

public class DistanceEstimator {

    // RSSI at 1 meter
    private static final int TX_POWER = -59;

    // Environmental factor
    private static final double N = 2.0;

    public static double calculateDistance(int rssi) {

        return Math.pow(10.0,
                ((double) TX_POWER - rssi) / (10 * N));

    }

}