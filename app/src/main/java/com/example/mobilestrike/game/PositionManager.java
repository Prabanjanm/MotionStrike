package com.example.mobilestrike.game;

public class PositionManager {

    private float x = 0;
    private float y = 0;

    public void update(float heading, String range){

        float distance;

        switch(range){

            case "VERY CLOSE":
                distance = 1f;
                break;

            case "CLOSE":
                distance = 2f;
                break;

            case "MEDIUM":
                distance = 4f;
                break;

            case "FAR":
                distance = 7f;
                break;

            default:
                distance = 10f;
        }

        double rad = Math.toRadians(heading);

        x += Math.cos(rad) * distance;
        y += Math.sin(rad) * distance;

    }

    public float getX(){
        return x;
    }

    public float getY(){
        return y;
    }

}