package com.example.mobilestrike.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mobilestrike.R;

public class MainMenuActivity extends AppCompatActivity {

    ImageButton startBtn;
    Button joinBtn, settingsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        startBtn = findViewById(R.id.startBtn);
        joinBtn = findViewById(R.id.joinBtn);
        settingsBtn = findViewById(R.id.settingsBtn);

        startBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainMenuActivity.this, GameActivity.class);
            startActivity(intent);
        });

        joinBtn.setOnClickListener(v -> {

        });

        settingsBtn.setOnClickListener(v -> {

        });

    }
}