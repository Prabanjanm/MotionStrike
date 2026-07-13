package com.example.mobilestrike.game;

public class FireValidator {

    private long lastFire = 0;

    public boolean canFire(long cooldown){

        long now = System.currentTimeMillis();

        if(now - lastFire >= cooldown){

            lastFire = now;

            return true;

        }

        return false;

    }

}