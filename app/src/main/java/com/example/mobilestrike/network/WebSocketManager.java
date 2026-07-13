package com.example.mobilestrike.network;

import android.util.Log;

import com.example.mobilestrike.PlayerManager;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import com.example.mobilestrike.model.PlayerPacket;
import java.net.URI;
import com.google.gson.Gson;
public class WebSocketManager {

    private WebSocketClient client;
    private final Gson gson = new Gson();
    private PlayerManager playerManager;
    public void sendPlayer(PlayerPacket packet) {

        if (client != null && client.isOpen()) {

            client.send(gson.toJson(packet));

        }

    }
    public WebSocketManager(PlayerManager manager){

        this.playerManager=manager;

    }

    public void connect(String ip){

        try{

            client=new WebSocketClient(
                    new URI("ws://"+ip+":8080")) {

                @Override
                public void onOpen(ServerHandshake handshake) {

                    Log.d("WS","Connected");

                }

                @Override
                public void onMessage(String message) {

                    playerManager.updatePlayers(message);

                }

                @Override
                public void onClose(int code,String reason,boolean remote) {

                    Log.d("WS","Closed");

                }

                @Override
                public void onError(Exception ex) {

                    ex.printStackTrace();

                }

            };

            client.connect();

        }

        catch(Exception e){

            e.printStackTrace();

        }

    }

    public void send(String json){

        if(client!=null && client.isOpen()){

            client.send(json);

        }

    }

}