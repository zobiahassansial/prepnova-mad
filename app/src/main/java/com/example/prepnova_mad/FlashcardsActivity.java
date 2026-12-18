package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class FlashcardsActivity extends AppCompatActivity {

    private Button btnCreateDeck, btnStudyNow1, btnStudyNow2;
    private boolean isFlipped1 = false;
    private boolean isFlipped2 = false;

    private final List<String> questions = new ArrayList<>();
    private final List<String> answers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcards);

        // Initialize Predefined Study Cards
        questions.add("Q: What is an Activity in Android?");
        answers.add("A: An Activity represents a single screen with a user interface.");

        questions.add("Q: What is Cloud Firestore?");
        answers.add("A: A flexible NoSQL database to store and sync data for client and server-side development.");

        // Bind UI Elements
        btnCreateDeck = findViewById(R.id.btnCreateDeck);
        btnStudyNow1 = findViewById(R.id.btnStudyNow1);
        btnStudyNow2 = findViewById(R.id.btnStudyNow2);

        // Create Deck Button -> Toast "AI generation will be available soon."
        btnCreateDeck.setOnClickListener(v -> Toast.makeText(FlashcardsActivity.this, "AI generation will be available soon.", Toast.LENGTH_SHORT).show());

        // Study Card 1 Flip
        btnStudyNow1.setOnClickListener(v -> {
            isFlipped1 = !isFlipped1;
            if (isFlipped1) {
                btnStudyNow1.setText(answers.get(0));
            } else {
                btnStudyNow1.setText(questions.get(0));
            }
        });

        // Study Card 2 Flip
        btnStudyNow2.setOnClickListener(v -> {
            isFlipped2 = !isFlipped2;
            if (isFlipped2) {
                btnStudyNow2.setText(answers.get(1));
            } else {
                btnStudyNow2.setText(questions.get(1));
            }
        });
    }
}