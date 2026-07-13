package com.example.mobilestrike.bluetooth;

public class RangeClassifier {

    public static String getRange(int rssi){

        if(rssi >= -78)
            return "VERY CLOSE";

        if(rssi >= -84)
            return "CLOSE";

        if(rssi >= -90)
            return "MEDIUM";

        if(rssi >= -96)
            return "FAR";

        return "OUT OF RANGE";

    }

}