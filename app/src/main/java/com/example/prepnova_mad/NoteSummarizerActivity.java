package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NoteSummarizerActivity extends AppCompatActivity {

    private TextView tvViewHistory;
    private EditText etSpecialInstructions;
    private Button btnGenerateSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_summarizer);

        // Bind UI Elements
        tvViewHistory = findViewById(R.id.tvViewHistory);
        etSpecialInstructions = findViewById(R.id.etSpecialInstructions);
        btnGenerateSummary = findViewById(R.id.btnGenerateSummary);
    }
}