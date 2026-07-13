package com.example.mobilestrike.activity;

import com.example.mobilestrike.bluetooth.RangeClassifier;
import android.view.MotionEvent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.widget.Toast;
import android.widget.ImageButton;


import java.util.ArrayList;
import java.util.List;
import com.example.mobilestrike.game.GameEngine;
import com.example.mobilestrike.bluetooth.BLEScanner;
import com.example.mobilestrike.bluetooth.BLEAdvertiser;
import com.example.mobilestrike.bluetooth.BLEScanner;

import android.util.Log;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.media.MediaPlayer;
import android.os.Vibrator;
import android.os.VibrationEffect;

import com.example.mobilestrike.bluetooth.DistanceEstimator;
import android.view.MotionEvent;
import com.example.mobilestrike.sensor.CompassManager;
import com.example.mobilestrike.PlayerManager;
import com.example.mobilestrike.model.PlayerPacket;
import com.example.mobilestrike.R;
import com.example.mobilestrike.network.WebSocketManager;
import com.example.mobilestrike.sensor.MotionSensorManager;
import android.widget.ProgressBar;
import com.example.mobilestrike.util.GameIdGenerator;
public class GameActivity extends AppCompatActivity {

    private ProgressBar myHealthBar;
    private ProgressBar enemyHealthBar;

    private GameEngine gameEngine;

    private BLEAdvertiser bleAdvertiser;
    private BLEScanner bleScanner;
    private Vibrator vibrator;
    private TextView distance;

    private TextView myHealthValue;
    private TextView enemyHealthValue;
    private ImageButton fireButton;
    private BluetoothManager bluetoothManager;
    private BluetoothAdapter bluetoothAdapter;



    private static final int REQUEST_BLUETOOTH = 100;
    PlayerPacket packet;
    PlayerManager playerManager;


    private String playerId =
            GameIdGenerator.generate();


    WebSocketManager webSocketManager;
    CompassManager compass;
    MotionSensorManager motion;
    ImageView crosshair;
    TextView pitch;
    TextView yaw;
    TextView roll;
    TextView bluetoothStatus;

    private MediaPlayer gunSound;

    private TextView weaponText;
    private float currentX = 0;
    private float currentY = 0;
    TextView heading;
    Handler handler = new Handler();

    private TextView rssi;


    Runnable update = new Runnable() {

        @Override
        public void run() {

            pitch.setText("Pitch : " + (int) motion.pitch);
            yaw.setText("Yaw : " + (int) motion.yaw);
            roll.setText("Roll : " + (int) motion.roll);
            heading.setText("Heading : " + (int) compass.heading + "°");
            packet.pitch = motion.pitch;
            packet.yaw = motion.yaw;
            packet.roll = motion.roll;
            packet.heading = compass.heading;
            if (packet.fire) {

                heading.setText("🔥 FIRE");

            } else {

                heading.setText("Heading : " + (int) compass.heading + "°");

            }

            webSocketManager.sendPlayer(packet);
            List<PlayerPacket> players =
                    new ArrayList<>(playerManager.getPlayers().values());

            for(PlayerPacket p : players){

                Log.d(
                        "PLAYER",
                        p.playerId +
                                " Health = " +
                                p.health
                );

            }
            for(PlayerPacket p : players){

                if(!p.playerId.equals(playerId)){

                    updateEnemyHealth(p.health);

                }else{

                    updateMyHealth(p.health);

                }

            }
            PlayerPacket enemy = null;

            for(PlayerPacket p :
                    playerManager.getPlayers().values()){

                if(!p.playerId.equals(playerId)){

                    enemy = p;

                    break;

                }

            }

            if(enemy != null){

                updateEnemyHealth(enemy.health);

            }
            int currentRSSI = bleScanner.getLastRSSI();

            rssi.setText("RSSI : " + currentRSSI);

            String zone = RangeClassifier.getRange(currentRSSI);
            packet.rssi = currentRSSI;

            packet.range = zone;

            gameEngine
                    .getPosition()
                    .update(
                            compass.heading,
                            zone
                    );

            packet.x =
                    gameEngine
                            .getPosition()
                            .getX();

            packet.y =
                    gameEngine
                            .getPosition()
                            .getY();

            distance.setText("Enemy : " + zone);

            float sensitivity = 3f;

            float targetX = motion.yaw * sensitivity;
            float targetY = motion.pitch * sensitivity;

            /* Limit movement */
            targetX = Math.max(-250f, Math.min(250f, targetX));
            targetY = Math.max(-250f, Math.min(250f, targetY));

            /* Smooth movement */
            currentX += (targetX - currentX) * 0.15f;
            currentY += (targetY - currentY) * 0.15f;

            crosshair.setTranslationX(currentX);
            crosshair.setTranslationY(currentY);



            if (currentRSSI != -100) {

                bluetoothStatus.setText("Bluetooth : PLAYER FOUND");

                rssi.setText("RSSI : " + currentRSSI + " dBm");

            } else {

                bluetoothStatus.setText("Bluetooth : SCANNING");

                rssi.setText("RSSI : --");

            }

            int rssiValue = bleScanner.getLastRSSI();

            if (rssiValue != -100) {

                bluetoothStatus.setText("Bluetooth : CONNECTED");
                rssi.setText("RSSI : " + rssiValue + " dBm");

            } else {

                bluetoothStatus.setText("Bluetooth : SCANNING");
                rssi.setText("RSSI : --");

            }
            handler.postDelayed(this, 30);

        }

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_game);
        gameEngine = new GameEngine();
        requestBluetoothPermissions();
        crosshair = findViewById(R.id.crosshair);
        fireButton = findViewById(R.id.fireButton);
        pitch=findViewById(R.id.pitch);
        yaw=findViewById(R.id.yaw);
        roll=findViewById(R.id.roll);
        heading = findViewById(R.id.heading);
        weaponText = findViewById(R.id.weaponText);
        bluetoothStatus = findViewById(R.id.bluetoothStatus);
        compass = new CompassManager(this);
        gunSound = MediaPlayer.create(this, R.raw.gun);

        rssi = findViewById(R.id.rssi);
        bluetoothStatus = findViewById(R.id.bluetoothStatus);



        vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);

        bleAdvertiser =
                new BLEAdvertiser(playerId);
        bleScanner = new BLEScanner(this);
        fireButton = findViewById(R.id.fireButton);
        distance = findViewById(R.id.distance);

        motion=new MotionSensorManager(this);
        myHealthBar = findViewById(R.id.myHealthBar);
        enemyHealthBar = findViewById(R.id.enemyHealthBar);

        myHealthValue = findViewById(R.id.myHealthValue);
        enemyHealthValue = findViewById(R.id.enemyHealthValue);
        updateMyHealth(100);

        updateEnemyHealth(100);


        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();

        if (adapter == null) {

            Log.d("BLE","Bluetooth Not Supported");

        } else {

            Log.d("BLE","Bluetooth Supported");

        }
        weaponText.setText(

                "Weapon : " +

                        gameEngine.getWeapon().getName()

        );
        weaponText.setText(

                "Weapon : "

                        + gameEngine.getWeapon().getName()

                        + "\nDamage : "

                        + gameEngine.getWeapon().getDamage()

        );
        bluetoothManager =
                getSystemService(BluetoothManager.class);

        bluetoothAdapter =
                bluetoothManager.getAdapter();

        if(bluetoothAdapter == null){

            Toast.makeText(
                    this,
                    "Bluetooth Not Supported",
                    Toast.LENGTH_LONG
            ).show();

            finish();

        }

        if (bluetoothAdapter.isEnabled()) {

            bluetoothStatus.setText("Bluetooth : ON");

        } else {

            bluetoothStatus.setText("Bluetooth : OFF");

            Toast.makeText(
                    this,
                    "Please Enable Bluetooth",
                    Toast.LENGTH_LONG
            ).show();

        }
        playerManager =
                new PlayerManager();

        webSocketManager =
                new WebSocketManager(playerManager);
        webSocketManager.connect("10.10.39.71");
        packet = new PlayerPacket();

        packet.playerId = playerId;
        fireButton.setOnTouchListener((v, event) -> {

            switch (event.getAction()) {

                case MotionEvent.ACTION_DOWN:

                    if (gunSound != null) {

                        gunSound.seekTo(0);

                        gunSound.start();

                    }

                    fireButton.animate()
                            .scaleX(0.9f)
                            .scaleY(0.9f)
                            .setDuration(80);

                    if (vibrator != null) {

                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                            vibrator.vibrate(
                                    VibrationEffect.createOneShot(
                                            30,
                                            VibrationEffect.DEFAULT_AMPLITUDE
                                    )
                            );

                        } else {

                            vibrator.vibrate(30);

                        }

                    }

                    crosshair.animate()
                            .scaleX(0.85f)
                            .scaleY(0.85f)
                            .setDuration(60);
                    if(gameEngine.fire()){

                        packet.fire = true;



                        packet.action = "HIT";

                        packet.damage =
                                gameEngine
                                        .getWeapon()
                                        .getDamage();

                        packet.targetId = "";
                        webSocketManager.sendPlayer(packet);

                    }else{

                        packet.fire = false;

                        return true;

                    }

                    break;

                case MotionEvent.ACTION_UP:
                    crosshair.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(60);

                packet.fire = false;

                webSocketManager.sendPlayer(packet);
                break;
                case MotionEvent.ACTION_CANCEL:

                    fireButton.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(80);

                    packet.fire = false;

                    break;
            }

            return true;
        });
    }

    private void requestBluetoothPermissions() {

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {

            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.BLUETOOTH_SCAN)
                    != PackageManager.PERMISSION_GRANTED ||

                    ContextCompat.checkSelfPermission(this,
                            Manifest.permission.BLUETOOTH_CONNECT)
                            != PackageManager.PERMISSION_GRANTED ||

                    ContextCompat.checkSelfPermission(this,
                            Manifest.permission.BLUETOOTH_ADVERTISE)
                            != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{
                                Manifest.permission.BLUETOOTH_SCAN,
                                Manifest.permission.BLUETOOTH_CONNECT,
                                Manifest.permission.BLUETOOTH_ADVERTISE
                        },
                        REQUEST_BLUETOOTH
                );

            }

        }

    }
    @Override
    protected void onResume() {
        super.onResume();

        motion.start();

        compass.start();
        bleScanner.start();
        bleAdvertiser.start();



        compass.start();

        handler.post(update);

    }

    @Override
    protected void onPause() {
        super.onPause();

        motion.stop();
        compass.stop();

        bleScanner.stop();
        bleAdvertiser.stop();


        compass.stop();

        handler.removeCallbacks(update);

    }
    private void updateMyHealth(int health){

        myHealthBar.setProgress(health);

        myHealthValue.setText(health + "%");

    }

    private void updateEnemyHealth(int health){

        enemyHealthBar.setProgress(health);

        enemyHealthValue.setText(health + "%");

    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (gunSound != null) {

            gunSound.release();

            gunSound = null;

        }

    }

}