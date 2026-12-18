package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView imgSplashLogo = findViewById(R.id.imgSplashLogo);
        TextView tvSplashTitle = findViewById(R.id.tvSplashTitle);
        TextView tvSplashTagline = findViewById(R.id.tvSplashTagline);

        // Animation
        Animation fadeInAnim = AnimationUtils.loadAnimation(this, R.anim.splash_fade_in);
        imgSplashLogo.startAnimation(fadeInAnim);
        tvSplashTitle.startAnimation(fadeInAnim);
        tvSplashTagline.startAnimation(fadeInAnim);

        // Delay 2 seconds then check authentication state and redirect
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser != null) {
                // Authenticated: check role and direct to dashboard
                Database.db.collection("users").document(currentUser.getUid()).get()
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful() && task.getResult() != null && task.getResult().exists()) {
                                DocumentSnapshot doc = task.getResult();
                                String role = doc.getString("role");
                                String plan = doc.getString("plan");

                                if ("admin".equalsIgnoreCase(role) || "admin".equalsIgnoreCase(plan)) {
                                    startActivity(new Intent(SplashActivity.this, AdminDashboardActivity.class));
                                } else {
                                    startActivity(new Intent(SplashActivity.this, StudentDashboardActivity.class));
                                }
                            } else {
                                startActivity(new Intent(SplashActivity.this, StudentDashboardActivity.class));
                            }
                            finish();
                        });
            } else {
                // Unauthenticated: direct to Login screen (MainActivity)
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 2000);
    }
}