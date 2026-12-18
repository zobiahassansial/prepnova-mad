package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FlashcardsActivity extends AppCompatActivity {

    private Button btnCreateDeck, btnStudyNow1, btnStudyNow2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcards);

        // Bind UI Elements
        btnCreateDeck = findViewById(R.id.btnCreateDeck);
        btnStudyNow1 = findViewById(R.id.btnStudyNow1);
        btnStudyNow2 = findViewById(R.id.btnStudyNow2);
    }
}