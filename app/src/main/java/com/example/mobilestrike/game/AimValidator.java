package com.example.mobilestrike.game;

public class AimValidator {

    public static boolean isStable(

            float pitch,

            float roll

    ){

        return Math.abs(pitch) < 20 &&
                Math.abs(roll) < 20;

    }

}