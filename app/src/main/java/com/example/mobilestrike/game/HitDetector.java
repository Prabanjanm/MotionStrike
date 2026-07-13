package com.example.mobilestrike.game;

public class HitDetector {

    public static boolean isAimingAtEnemy(
            float shooterHeading,
            float targetHeading
    ){

        float difference =
                Math.abs(shooterHeading-targetHeading);

        if(difference>180)
            difference = 360-difference;

        return difference<=15;

    }

    public static boolean canHit(

            boolean fire,

            String range

    ){

        if(!fire)
            return false;

        return !range.equals("OUT OF RANGE");

    }


}