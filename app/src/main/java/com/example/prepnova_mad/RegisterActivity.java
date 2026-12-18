package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etRegisterName, etRegisterEmail, etRegisterPassword, etRegisterConfirmPassword;
    private Button btnRegister, btnGoogleRegister;
    private TextView tvGoToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Bind UI Elements
        etRegisterName = findViewById(R.id.etRegisterName);
        etRegisterEmail = findViewById(R.id.etRegisterEmail);
        etRegisterPassword = findViewById(R.id.etRegisterPassword);
        etRegisterConfirmPassword = findViewById(R.id.etRegisterConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnGoogleRegister = findViewById(R.id.btnGoogleRegister);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);

        // Temporary Navigation to Dashboard on Registration
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, StudentDashboardActivity.class);
            startActivity(intent);
        });

        btnGoogleRegister.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, StudentDashboardActivity.class);
            startActivity(intent);
        });

        // Navigate back to Login Screen
        tvGoToLogin.setOnClickListener(v -> {
            finish();
        });
    }
}