package com.example.mobilestrike.bluetooth;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import android.bluetooth.le.ScanRecord;

import android.bluetooth.le.ScanFilter;
import android.os.ParcelUuid;

import com.example.mobilestrike.bluetooth.RSSIFilter;

import java.util.ArrayList;
import java.util.List;
import androidx.core.content.ContextCompat;

public class BLEScanner {

    private final Context context;
    private BluetoothLeScanner scanner;

    private RSSIFilter rssiFilter = new RSSIFilter();
    private int lastRSSI = -100;
    private String lastDeviceName = "";
    private final HashMap<String,Integer> nearbyPlayers =
            new HashMap<>();

    public BLEScanner(Context context) {

        this.context = context;

        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();

        if (adapter != null) {
            scanner = adapter.getBluetoothLeScanner();
        }

    }

    private final ScanCallback scanCallback = new ScanCallback() {

        @Override
        public void onScanResult(int callbackType, ScanResult result) {

            try {

                BluetoothDevice device = result.getDevice();

                lastRSSI = rssiFilter.filter(result.getRssi());

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

                    if (ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.BLUETOOTH_CONNECT)
                            != PackageManager.PERMISSION_GRANTED) {

                        return;
                    }

                }

                ScanRecord record = result.getScanRecord();

                if(record == null)
                    return;

                byte[] data =
                        record.getServiceData(
                                new ParcelUuid(
                                        BLEConstants.SERVICE_UUID
                                )
                        );

                if(data == null)
                    return;

                String gameId =
                        new String(
                                data,
                                StandardCharsets.UTF_8
                        );

                lastDeviceName = gameId;

                nearbyPlayers.put(
                        gameId,
                        lastRSSI
                );

                Log.d(
                        "BLE",
                        gameId + " RSSI = " + lastRSSI
                );

            } catch (SecurityException e) {

                e.printStackTrace();

            }

        }

    };


    public HashMap<String,Integer> getNearbyPlayers(){

        return nearbyPlayers;

    }
    
    public void start() {

        if (scanner == null)
            return;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.BLUETOOTH_SCAN)
                    != PackageManager.PERMISSION_GRANTED) {

                Log.d("BLE", "SCAN permission missing");

                return;

            }

        }

        try {

            ScanSettings settings =
                    new ScanSettings.Builder()
                            .setScanMode(
                                    ScanSettings.SCAN_MODE_LOW_LATENCY
                            )
                            .build();

            List<ScanFilter> filters = new ArrayList<>();

            filters.add(
                    new ScanFilter.Builder()
                            .setServiceUuid(
                                    new ParcelUuid(
                                            BLEConstants.SERVICE_UUID
                                    )
                            )
                            .build()
            );

            scanner.startScan(
                    filters,
                    settings,
                    scanCallback
            );

            Log.d("BLE", "Scanning Started");

        } catch (SecurityException e) {

            e.printStackTrace();

        }

    }
    
    

    public void stop() {

        if (scanner == null)
            return;

        try {

            scanner.stopScan(scanCallback);

            Log.d("BLE", "Scanning Stopped");

        } catch (SecurityException e) {

            e.printStackTrace();

        }

    }

    public int getLastRSSI() {
        return lastRSSI;
    }

    public String getLastDeviceName() {
        return lastDeviceName;
    }

}