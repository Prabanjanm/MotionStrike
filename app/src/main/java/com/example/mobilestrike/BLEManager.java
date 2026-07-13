package com.example.mobilestrike;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;

public class BLEManager {

    private BluetoothAdapter bluetoothAdapter;

    private BluetoothLeScanner scanner;

    public BLEManager(Context context){

        BluetoothManager manager =
                (BluetoothManager)
                        context.getSystemService(Context.BLUETOOTH_SERVICE);

        bluetoothAdapter =
                manager.getAdapter();

        scanner =
                bluetoothAdapter.getBluetoothLeScanner();

    }

    public BluetoothLeScanner getScanner(){

        return scanner;

    }

}