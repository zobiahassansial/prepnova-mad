package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private EditText etSettingsName, etSettingsEmail;
    private Button btnSaveProfile, btnManageSubscription, btnChangePassword, btnSettingsSignOut;
    private Switch swDarkMode, swNotifications, swAutoSync;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Bind UI Elements
        etSettingsName = findViewById(R.id.etSettingsName);
        etSettingsEmail = findViewById(R.id.etSettingsEmail);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnManageSubscription = findViewById(R.id.btnManageSubscription);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnSettingsSignOut = findViewById(R.id.btnSettingsSignOut);
        swDarkMode = findViewById(R.id.swDarkMode);
        swNotifications = findViewById(R.id.swNotifications);
        swAutoSync = findViewById(R.id.swAutoSync);

        // Sign Out -> Return to Login Screen
        btnSettingsSignOut.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}