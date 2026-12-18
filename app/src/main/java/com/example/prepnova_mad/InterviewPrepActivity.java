package com.example.prepnova_mad;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class InterviewPrepActivity extends AppCompatActivity {

    private Button btnPracticeBehavioral, btnPracticeTechnical, btnPracticeProduct, btnPracticeGeneral;
    private Button btnLaunchCopilot;
    private final Map<String, String> categoryQuestions = new HashMap<>();
    private final Map<String, String> categoryAnswers = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_interview_prep);

        // Predefined Questions & Guidance
        categoryQuestions.put("Behavioral", "Tell me about a time you faced a tough technical challenge and how you solved it.");
        categoryAnswers.put("Behavioral", "Use the STAR method: Situation, Task, Action, Result. Highlight teamwork and problem solving.");

        categoryQuestions.put("Technical", "Explain the difference between SQLite and Firebase Firestore.");
        categoryAnswers.put("Technical", "SQLite is a local relational database on device. Firestore is a cloud-hosted NoSQL real-time document database.");

        categoryQuestions.put("Product", "How would you improve the user experience of a mobile learning application?");
        categoryAnswers.put("Product", "Focus on clean navigation, offline support, push notifications, and fast loading times.");

        categoryQuestions.put("General", "Why do you want to pursue a career in Android Mobile Application Development?");
        categoryAnswers.put("General", "Discuss your passion for mobile apps, user interface design, and ubiquitous computing.");

        // Bind UI Elements
        btnPracticeBehavioral = findViewById(R.id.btnPracticeBehavioral);
        btnPracticeTechnical = findViewById(R.id.btnPracticeTechnical);
        btnPracticeProduct = findViewById(R.id.btnPracticeProduct);
        btnPracticeGeneral = findViewById(R.id.btnPracticeGeneral);
        btnLaunchCopilot = findViewById(R.id.btnLaunchCopilot);

        // Category Selection
        btnPracticeBehavioral.setOnClickListener(v -> showCategoryQuestion("Behavioral"));
        btnPracticeTechnical.setOnClickListener(v -> showCategoryQuestion("Technical"));
        btnPracticeProduct.setOnClickListener(v -> showCategoryQuestion("Product"));
        btnPracticeGeneral.setOnClickListener(v -> showCategoryQuestion("General"));

        // Interview Copilot -> Toast "AI generation will be available soon."
        btnLaunchCopilot.setOnClickListener(v -> Toast.makeText(InterviewPrepActivity.this, "AI generation will be available soon.", Toast.LENGTH_SHORT).show());
    }

    private void showCategoryQuestion(String category) {
        String question = categoryQuestions.get(category);
        String guidance = categoryAnswers.get(category);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(category + " Question");
        builder.setMessage(question);

        final EditText answerInput = new EditText(this);
        answerInput.setHint("Type your answer here...");
        builder.setView(answerInput);

        builder.setPositiveButton("Check Guidance", (dialog, which) -> {
            String answer = answerInput.getText().toString().trim();
            if (answer.isEmpty()) {
                Toast.makeText(this, "Please enter an answer first.", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(InterviewPrepActivity.this)
                    .setTitle("Suggested Guidance")
                    .setMessage("Your Answer:\n" + answer + "\n\nSuggested Guidance:\n" + guidance)
                    .setPositiveButton("Got It!", null)
                    .show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}