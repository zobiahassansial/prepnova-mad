package com.example.prepnova_mad;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class ResumeBuilderActivity extends AppCompatActivity {

    private Button btnSaveResume, btnExportPdf, btnGenerateResume;
    private RadioGroup rgTone;
    private RadioButton rbProfessional, rbFormal, rbMinimal;
    private CheckBox cbIncludeCoverLetter;
    private EditText etJobDescription, etResumeFullName, etResumeEmail, etResumePhone;
    private TextView tvPreviewName, tvPreviewContact;

    private FirebaseAuth mAuth;
    private String currentUserId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_builder);

        mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            currentUserId = user.getUid();
        }

        // Bind UI Elements
        btnSaveResume = findViewById(R.id.btnSaveResume);
        btnExportPdf = findViewById(R.id.btnExportPdf);
        btnGenerateResume = findViewById(R.id.btnGenerateResume);
        rgTone = findViewById(R.id.rgTone);
        rbProfessional = findViewById(R.id.rbProfessional);
        rbFormal = findViewById(R.id.rbFormal);
        rbMinimal = findViewById(R.id.rbMinimal);
        cbIncludeCoverLetter = findViewById(R.id.cbIncludeCoverLetter);
        etJobDescription = findViewById(R.id.etJobDescription);
        etResumeFullName = findViewById(R.id.etResumeFullName);
        etResumeEmail = findViewById(R.id.etResumeEmail);
        etResumePhone = findViewById(R.id.etResumePhone);
        tvPreviewName = findViewById(R.id.tvPreviewName);
        tvPreviewContact = findViewById(R.id.tvPreviewContact);

        // Load existing resume data from Firestore
        if (!currentUserId.isEmpty()) {
            loadResumeFromFirestore();
        }

        // AI Generation Button -> Toast "AI generation will be available soon."
        btnGenerateResume.setOnClickListener(v -> Toast.makeText(ResumeBuilderActivity.this, "AI generation will be available soon.", Toast.LENGTH_SHORT).show());

        // Save Resume to Firestore
        btnSaveResume.setOnClickListener(v -> saveResumeToFirestore());

        // Export PDF
        btnExportPdf.setOnClickListener(v -> exportResumeToPdf());
    }

    private void loadResumeFromFirestore() {
        Database.db.collection("resumes").document(currentUserId).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        String name = doc.getString("name");
                        String email = doc.getString("email");
                        String phone = doc.getString("phone");
                        String jobDesc = doc.getString("jobDescription");

                        if (name != null) etResumeFullName.setText(name);
                        if (email != null) etResumeEmail.setText(email);
                        if (phone != null) etResumePhone.setText(phone);
                        if (jobDesc != null) etJobDescription.setText(jobDesc);

                        updatePreviewText(name, email, phone, jobDesc);
                    }
                });
    }

    private void updatePreviewText(String name, String email, String phone, String jobDesc) {
        if (!TextUtils.isEmpty(name)) tvPreviewName.setText(name);

        int selectedId = rgTone.getCheckedRadioButtonId();
        String tone = "Professional";
        if (selectedId == R.id.rbFormal) tone = "Formal";
        else if (selectedId == R.id.rbMinimal) tone = "Minimal";

        boolean includeCoverLetter = cbIncludeCoverLetter.isChecked();

        StringBuilder sb = new StringBuilder();
        sb.append(email).append(" • ").append(phone);
        sb.append("\n\nTone: ").append(tone);
        if (!TextUtils.isEmpty(jobDesc)) {
            sb.append("\nTarget Role: ").append(jobDesc);
        }
        if (includeCoverLetter) {
            sb.append("\n\nCover Letter Included");
        }

        tvPreviewContact.setText(sb.toString());
    }

    private void saveResumeToFirestore() {
        if (currentUserId.isEmpty()) {
            Toast.makeText(this, "User not authenticated", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = etResumeFullName.getText().toString().trim();
        String email = etResumeEmail.getText().toString().trim();
        String phone = etResumePhone.getText().toString().trim();
        String jobDesc = etJobDescription.getText().toString().trim();

        Map<String, Object> resumeMap = new HashMap<>();
        resumeMap.put("userId", currentUserId);
        resumeMap.put("name", name);
        resumeMap.put("email", email);
        resumeMap.put("phone", phone);
        resumeMap.put("jobDescription", jobDesc);
        resumeMap.put("updatedAt", System.currentTimeMillis());

        Database.db.collection("resumes").document(currentUserId).set(resumeMap)
                .addOnSuccessListener(aVoid -> Toast.makeText(ResumeBuilderActivity.this, "Resume saved to Firestore!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(ResumeBuilderActivity.this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
    }

    private void exportResumeToPdf() {
        String name = etResumeFullName.getText().toString().trim();
        if (name.isEmpty()) name = "PrepNova_Resume";

        PdfDocument document = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
        PdfDocument.Page page = document.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();

        paint.setTextSize(20);
        paint.setFakeBoldText(true);
        canvas.drawText(name, 40, 50, paint);

        paint.setTextSize(12);
        paint.setFakeBoldText(false);
        canvas.drawText("Email: " + etResumeEmail.getText().toString(), 40, 80, paint);
        canvas.drawText("Phone: " + etResumePhone.getText().toString(), 40, 100, paint);
        canvas.drawText("Job Target: " + etJobDescription.getText().toString(), 40, 120, paint);

        document.finishPage(page);

        File pdfFile = new File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), name + "_Resume.pdf");
        try {
            document.writeTo(new FileOutputStream(pdfFile));
            document.close();
            Toast.makeText(this, "PDF Exported: " + pdfFile.getName(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            document.close();
            Toast.makeText(this, "PDF Export failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}