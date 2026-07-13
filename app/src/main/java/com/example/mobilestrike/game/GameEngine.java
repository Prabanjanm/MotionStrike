package com.example.mobilestrike.game;

public class GameEngine {

    private Weapon currentWeapon=
            WeaponManager.PISTOL;

    private CooldownManager cooldown=
            new CooldownManager();

    private PositionManager position =
            new PositionManager();

    private GameState gameState =
            new GameState();

    public GameState getGameState(){

        return gameState;

    }

    public PositionManager getPosition(){

        return position;

    }

    private HealthManager health=
            new HealthManager();

    public boolean fire(){

        return cooldown.canFire(currentWeapon);

    }

    public Weapon getWeapon(){

        return currentWeapon;

    }

    public HealthManager getHealth(){

        return health;

    }

}