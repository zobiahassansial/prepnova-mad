package com.example.prepnova_mad;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.HashMap;
import java.util.Map;

public class SettingsActivity extends AppCompatActivity {

    private EditText etSettingsName, etSettingsEmail;
    private Button btnSaveProfile, btnManageSubscription, btnChangePassword, btnSettingsSignOut;
    private Switch swDarkMode, swNotifications, swAutoSync;

    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();
        prefs = getSharedPreferences("PrepNovaPrefs", MODE_PRIVATE);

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

        // Lab 8: Load SharedPreferences
        boolean isDarkMode = prefs.getBoolean("darkMode", true);
        swDarkMode.setChecked(isDarkMode);

        swDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("darkMode", isChecked).apply();
            Toast.makeText(SettingsActivity.this, "Preference saved to SharedPreferences", Toast.LENGTH_SHORT).show();
        });

        // Load Authenticated User Info
        if (currentUser != null) {
            etSettingsEmail.setText(currentUser.getEmail());
            loadUserProfileFromFirestore(currentUser.getUid());
        }

        // Save Profile
        btnSaveProfile.setOnClickListener(v -> saveProfileChanges());

        // Change Password
        btnChangePassword.setOnClickListener(v -> showChangePasswordDialog());

        // Lab 9: Firebase Realtime Database Student Feedback
        btnManageSubscription.setText("Submit App Feedback");
        btnManageSubscription.setOnClickListener(v -> FeedbackDialog.show(SettingsActivity.this));

        // Firebase Sign Out
        btnSettingsSignOut.setOnClickListener(v -> {
            mAuth.signOut();
            Intent intent = new Intent(SettingsActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void loadUserProfileFromFirestore(String uid) {
        Database.db.collection("users").document(uid).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        String name = doc.getString("name");
                        if (name != null) etSettingsName.setText(name);
                    }
                });
    }

    private void saveProfileChanges() {
        if (currentUser == null) return;

        String name = etSettingsName.getText().toString().trim();
        if (TextUtils.isEmpty(name)) {
            etSettingsName.setError("Name required");
            return;
        }

        Map<String, Object> updateMap = new HashMap<>();
        updateMap.put("name", name);

        Database.db.collection("users").document(currentUser.getUid()).update(updateMap)
                .addOnSuccessListener(aVoid -> Toast.makeText(SettingsActivity.this, "Profile updated successfully!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(SettingsActivity.this, "Update failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
    }

    private void showChangePasswordDialog() {
        if (currentUser == null) return;

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Change Password");

        final EditText newPassInput = new EditText(this);
        newPassInput.setHint("Enter new password (min 6 chars)");
        builder.setView(newPassInput);

        builder.setPositiveButton("Update Password", (dialog, which) -> {
            String newPassword = newPassInput.getText().toString().trim();
            if (newPassword.length() >= 6) {
                currentUser.updatePassword(newPassword)
                        .addOnSuccessListener(aVoid -> Toast.makeText(SettingsActivity.this, "Password updated successfully!", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e -> Toast.makeText(SettingsActivity.this, "Password update failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
            } else {
                Toast.makeText(SettingsActivity.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}