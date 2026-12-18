package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class StudyPlannerActivity extends AppCompatActivity {

    private Button btnCalendarView, btnStudyTimer, btnAiGenerateSchedule;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_planner);

        // Bind UI Elements
        btnCalendarView = findViewById(R.id.btnCalendarView);
        btnStudyTimer = findViewById(R.id.btnStudyTimer);
        btnAiGenerateSchedule = findViewById(R.id.btnAiGenerateSchedule);
    }
}