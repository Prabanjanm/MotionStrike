package com.example.mobilestrike.game;

import com.example.mobilestrike.model.PlayerPacket;

import java.util.HashMap;

public class GameState {

    private final HashMap<String, PlayerPacket> players =
            new HashMap<>();

    public void updatePlayer(PlayerPacket packet){

        players.put(packet.playerId, packet);

    }

    public HashMap<String,PlayerPacket> getPlayers(){

        return players;

    }

}