package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class StudentDashboardActivity extends AppCompatActivity {

    private ImageView btnNavSettings;
    private Button btnContinueStudyPlan;
    private Button btnNavResume, btnNavPlanner, btnNavFlashcards, btnNavInterview, btnNavSummarizer, btnNavScanner;
    private Button btnNavAdmin, btnNavLogout;
    private LinearLayout cardResumes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        // Bind UI Elements
        btnNavSettings = findViewById(R.id.btnNavSettings);
        btnContinueStudyPlan = findViewById(R.id.btnContinueStudyPlan);
        btnNavResume = findViewById(R.id.btnNavResume);
        btnNavPlanner = findViewById(R.id.btnNavPlanner);
        btnNavFlashcards = findViewById(R.id.btnNavFlashcards);
        btnNavInterview = findViewById(R.id.btnNavInterview);
        btnNavSummarizer = findViewById(R.id.btnNavSummarizer);
        btnNavScanner = findViewById(R.id.btnNavScanner);
        btnNavAdmin = findViewById(R.id.btnNavAdmin);
        btnNavLogout = findViewById(R.id.btnNavLogout);
        cardResumes = findViewById(R.id.cardResumes);

        // Top Settings Button
        btnNavSettings.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        // Banner Continue Study Plan Button
        btnContinueStudyPlan.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, StudyPlannerActivity.class);
            startActivity(intent);
        });

        // Module 1: Resume Builder
        btnNavResume.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, ResumeBuilderActivity.class);
            startActivity(intent);
        });

        if (cardResumes != null) {
            cardResumes.setOnClickListener(v -> {
                Intent intent = new Intent(StudentDashboardActivity.this, ResumeBuilderActivity.class);
                startActivity(intent);
            });
        }

        // Module 2: Study Planner
        btnNavPlanner.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, StudyPlannerActivity.class);
            startActivity(intent);
        });

        // Module 3: Flashcards
        btnNavFlashcards.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, FlashcardsActivity.class);
            startActivity(intent);
        });

        // Module 4: Interview Prep
        btnNavInterview.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, InterviewPrepActivity.class);
            startActivity(intent);
        });

        // Module 5: Note Summarizer
        btnNavSummarizer.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, NoteSummarizerActivity.class);
            startActivity(intent);
        });

        // Module 6: Document Scanner
        btnNavScanner.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, DocScannerActivity.class);
            startActivity(intent);
        });

        // Temporary Admin Access for UI Testing
        btnNavAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, AdminDashboardActivity.class);
            startActivity(intent);
        });

        // Logout Button -> Return to Login Screen
        btnNavLogout.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}