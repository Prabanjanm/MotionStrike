package com.example.mobilestrike.game;

public class Weapon {

    private String name;

    private int damage;

    private long cooldown;

    private int range;

    public Weapon(
            String name,
            int damage,
            long cooldown,
            int range
    ){

        this.name=name;
        this.damage=damage;
        this.cooldown=cooldown;
        this.range=range;

    }

    public String getName(){

        return name;

    }

    public int getDamage(){

        return damage;

    }

    public long getCooldown(){

        return cooldown;

    }

    public int getRange(){

        return range;

    }

}