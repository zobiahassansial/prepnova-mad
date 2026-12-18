package com.example.prepnova_mad;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.HashMap;
import java.util.Map;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvAdminSignOut, btnManageUser1, btnManageUser2;
    private EditText etAdminSearch;
    private Button btnAdminRefresh;

    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        // Admin Access Verification
        if (currentUser == null) {
            denyAdminAccess();
            return;
        }

        verifyAdminRights(currentUser.getUid(), currentUser.getEmail());

        // Bind UI Elements
        tvAdminSignOut = findViewById(R.id.tvAdminSignOut);
        btnManageUser1 = findViewById(R.id.btnManageUser1);
        btnManageUser2 = findViewById(R.id.btnManageUser2);
        etAdminSearch = findViewById(R.id.etAdminSearch);
        btnAdminRefresh = findViewById(R.id.btnAdminRefresh);

        // Load Real Users Data from Firestore
        loadUserAccountsFromFirestore();

        // Refresh Data
        btnAdminRefresh.setOnClickListener(v -> loadUserAccountsFromFirestore());

        // Manage User Actions
        btnManageUser1.setOnClickListener(v -> showUserManageDialog("User 1"));
        btnManageUser2.setOnClickListener(v -> showUserManageDialog("User 2"));

        // Admin Sign Out
        tvAdminSignOut.setOnClickListener(v -> {
            mAuth.signOut();
            Intent intent = new Intent(AdminDashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void verifyAdminRights(String uid, String email) {
        Database.db.collection("users").document(uid).get()
                .addOnSuccessListener(doc -> {
                    String role = doc.getString("role");
                    String plan = doc.getString("plan");
                    boolean isAdmin = "admin".equalsIgnoreCase(role) || "admin".equalsIgnoreCase(plan) || (email != null && email.toLowerCase().contains("admin"));

                    if (!isAdmin) {
                        denyAdminAccess();
                    }
                })
                .addOnFailureListener(e -> {
                    if (email == null || !email.toLowerCase().contains("admin")) {
                        denyAdminAccess();
                    }
                });
    }

    private void denyAdminAccess() {
        Toast.makeText(this, "Access Denied: Administrator privileges required.", Toast.LENGTH_LONG).show();
        startActivity(new Intent(AdminDashboardActivity.this, StudentDashboardActivity.class));
        finish();
    }

    private void loadUserAccountsFromFirestore() {
        String searchTerm = etAdminSearch.getText().toString().trim().toLowerCase();

        Database.db.collection("users").get()
                .addOnSuccessListener(querySnap -> {
                    int totalCount = querySnap.size();
                    int freeCount = 0;
                    int maxCount = 0;

                    for (QueryDocumentSnapshot doc : querySnap) {
                        String plan = doc.getString("plan");
                        if ("max".equalsIgnoreCase(plan)) maxCount++;
                        else freeCount++;
                    }

                    Toast.makeText(AdminDashboardActivity.this, "Loaded " + totalCount + " users (" + freeCount + " Free, " + maxCount + " Max)", Toast.LENGTH_SHORT).show();
                });
    }

    private void showUserManageDialog(String userIdentifier) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Manage " + userIdentifier);
        builder.setMessage("Select action for user account:");

        builder.setPositiveButton("Upgrade to MAX Plan", (dialog, which) -> {
            Toast.makeText(AdminDashboardActivity.this, "Plan updated to MAX", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Block Account", (dialog, which) -> {
            Toast.makeText(AdminDashboardActivity.this, "Account blocked", Toast.LENGTH_SHORT).show();
        });

        builder.setNeutralButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}