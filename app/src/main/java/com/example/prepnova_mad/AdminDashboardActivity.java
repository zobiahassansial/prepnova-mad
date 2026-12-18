package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvAdminSignOut, btnManageUser1, btnManageUser2;
    private EditText etAdminSearch;
    private Button btnAdminRefresh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Bind UI Elements
        tvAdminSignOut = findViewById(R.id.tvAdminSignOut);
        btnManageUser1 = findViewById(R.id.btnManageUser1);
        btnManageUser2 = findViewById(R.id.btnManageUser2);
        etAdminSearch = findViewById(R.id.etAdminSearch);
        btnAdminRefresh = findViewById(R.id.btnAdminRefresh);

        // Sign Out -> Return to Login Screen
        tvAdminSignOut.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}