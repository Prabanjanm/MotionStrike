package com.example.mobilestrike.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.os.ParcelUuid;
public class BLEAdvertiser {

    private BluetoothLeAdvertiser advertiser;

    private final String gameId;

    private final AdvertiseCallback advertiseCallback =
            new AdvertiseCallback(){};

    public BLEAdvertiser(String gameId){

        this.gameId = gameId;

        BluetoothAdapter adapter =
                BluetoothAdapter.getDefaultAdapter();

        if(adapter!=null){

            advertiser =
                    adapter.getBluetoothLeAdvertiser();

        }

    }

    public void start() {

        if (advertiser == null)
            return;

        AdvertiseSettings settings =
                new AdvertiseSettings.Builder()
                        .setAdvertiseMode(
                                AdvertiseSettings.ADVERTISE_MODE_LOW_LATENCY
                        )
                        .setConnectable(false)
                        .setTimeout(0)
                        .build();

        AdvertiseData data =
                new AdvertiseData.Builder()

                        .addServiceUuid(
                                new ParcelUuid(
                                        BLEConstants.SERVICE_UUID
                                )
                        )

                        .addServiceData(

                                new ParcelUuid(
                                        BLEConstants.SERVICE_UUID
                                ),

                                gameId.getBytes()

                        )

                        .build();
        try {

            advertiser.startAdvertising(
                    settings,
                    data,
                    advertiseCallback
            );

        } catch (SecurityException e) {

            e.printStackTrace();

        }

    }

    public void stop() {

        if (advertiser == null)
            return;

        try {

            advertiser.stopAdvertising(advertiseCallback);

        } catch (SecurityException e) {

            e.printStackTrace();

        }

    }

}