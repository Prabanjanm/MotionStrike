package com.example.mobilestrike.game;

public class CooldownManager {

    private long lastFireTime=0;

    public boolean canFire(Weapon weapon){

        long now=System.currentTimeMillis();

        if(now-lastFireTime>=weapon.getCooldown()){

            lastFireTime=now;

            return true;

        }

        return false;

    }

}