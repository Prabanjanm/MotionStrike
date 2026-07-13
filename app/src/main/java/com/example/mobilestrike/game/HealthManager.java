package com.example.mobilestrike.game;

public class HealthManager {

    private int health=100;

    public void damage(int amount){

        health-=amount;

        if(health<0)
            health=0;

    }

    public void heal(int amount){

        health+=amount;

        if(health>100)
            health=100;

    }

    public int getHealth(){

        return health;

    }

    public boolean isDead(){

        return health<=0;

    }

}