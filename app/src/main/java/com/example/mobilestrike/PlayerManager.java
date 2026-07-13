package com.example.mobilestrike;

import com.example.mobilestrike.model.GameStatePacket;
import com.example.mobilestrike.model.PlayerPacket;
import com.google.gson.Gson;
import android.util.Log;
import java.util.HashMap;

public class PlayerManager {

    private final Gson gson = new Gson();

    private final HashMap<String, PlayerPacket> players =
            new HashMap<>();

    public void updatePlayers(String json){

        Log.d("SERVER_JSON", json);

        try{

            GameStatePacket state =
                    gson.fromJson(
                            json,
                            GameStatePacket.class
                    );

            if(state==null){

                Log.d("SERVER_JSON","STATE NULL");

                return;

            }

            if(state.players==null){

                Log.d("SERVER_JSON","PLAYERS NULL");

                return;

            }

            players.clear();

            players.putAll(state.players);

        }

        catch(Exception e){

            Log.e("SERVER_JSON","JSON ERROR",e);

        }

    }

    public PlayerPacket getPlayer(String id){

        return players.get(id);

    }

    public HashMap<String, PlayerPacket> getPlayers(){

        return players;

    }

}