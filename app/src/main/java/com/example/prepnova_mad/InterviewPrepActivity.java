package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class InterviewPrepActivity extends AppCompatActivity {

    private Button btnPracticeBehavioral, btnPracticeTechnical, btnPracticeProduct, btnPracticeGeneral;
    private Button btnLaunchCopilot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_interview_prep);

        // Bind UI Elements
        btnPracticeBehavioral = findViewById(R.id.btnPracticeBehavioral);
        btnPracticeTechnical = findViewById(R.id.btnPracticeTechnical);
        btnPracticeProduct = findViewById(R.id.btnPracticeProduct);
        btnPracticeGeneral = findViewById(R.id.btnPracticeGeneral);
        btnLaunchCopilot = findViewById(R.id.btnLaunchCopilot);
    }
}