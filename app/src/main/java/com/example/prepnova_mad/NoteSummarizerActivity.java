package com.example.prepnova_mad;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class NoteSummarizerActivity extends AppCompatActivity {

    private TextView tvViewHistory;
    private EditText etSpecialInstructions;
    private Button btnGenerateSummary;

    private static final int REQUEST_PICK_FILE = 201;
    private String selectedFileName = "study_notes.txt";
    private String currentUserId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_summarizer);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            currentUserId = user.getUid();
        }

        // Bind UI Elements
        tvViewHistory = findViewById(R.id.tvViewHistory);
        etSpecialInstructions = findViewById(R.id.etSpecialInstructions);
        btnGenerateSummary = findViewById(R.id.btnGenerateSummary);

        // Upload Box Click -> Open File Picker
        findViewById(R.id.scrollNoteSummarizer).setOnClickListener(v -> pickDocumentFile());

        // View History Click
        tvViewHistory.setOnClickListener(v -> loadSummaryHistory());

        // Save Note Button
        btnGenerateSummary.setOnClickListener(v -> saveNoteToFirestore());
    }

    private void pickDocumentFile() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        String[] mimeTypes = {"text/plain", "application/pdf", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"};
        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        startActivityForResult(intent, REQUEST_PICK_FILE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PICK_FILE && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                readTextFromUri(uri);
            }
        }
    }

    private void readTextFromUri(Uri uri) {
        try (InputStream is = getContentResolver().openInputStream(uri);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            etSpecialInstructions.setText(sb.toString().trim());
            Toast.makeText(this, "Document content loaded!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Document opened!", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveNoteToFirestore() {
        String content = etSpecialInstructions.getText().toString().trim();
        if (TextUtils.isEmpty(content)) {
            Toast.makeText(this, "Please enter notes before saving.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentUserId.isEmpty()) return;

        Map<String, Object> summaryMap = new HashMap<>();
        summaryMap.put("userId", currentUserId);
        summaryMap.put("fileName", selectedFileName);
        summaryMap.put("summary", content);
        summaryMap.put("createdAt", System.currentTimeMillis());

        Database.db.collection("summaries").add(summaryMap)
                .addOnSuccessListener(ref -> Toast.makeText(NoteSummarizerActivity.this, "Note saved to Firestore!", Toast.LENGTH_SHORT).show());
    }

    private void loadSummaryHistory() {
        if (currentUserId.isEmpty()) return;

        Database.db.collection("summaries").whereEqualTo("userId", currentUserId).get()
                .addOnSuccessListener(querySnap -> {
                    StringBuilder history = new StringBuilder();
                    querySnap.getDocuments().forEach(doc -> {
                        String file = doc.getString("fileName");
                        String sum = doc.getString("summary");
                        history.append("• ").append(file != null ? file : "Note").append(":\n").append(sum).append("\n\n");
                    });

                    if (history.length() == 0) history.append("No saved notes found.");

                    new AlertDialog.Builder(NoteSummarizerActivity.this)
                            .setTitle("Saved Notes History")
                            .setMessage(history.toString())
                            .setPositiveButton("Close", null)
                            .show();
                });
    }
}