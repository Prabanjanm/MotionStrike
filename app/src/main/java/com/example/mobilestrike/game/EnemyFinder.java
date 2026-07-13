package com.example.mobilestrike.game;

import com.example.mobilestrike.model.PlayerPacket;

import java.util.HashMap;

public class EnemyFinder {

    public static PlayerPacket getEnemy(

            String myId,

            HashMap<String,PlayerPacket> players

    ){

        for(PlayerPacket player:players.values()){

            if(!player.playerId.equals(myId))

                return player;

        }

        return null;

    }

}