package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResumeBuilderActivity extends AppCompatActivity {

    private Button btnSaveResume, btnExportPdf, btnGenerateResume;
    private RadioGroup rgTone;
    private RadioButton rbProfessional, rbFormal, rbMinimal;
    private CheckBox cbIncludeCoverLetter;
    private EditText etJobDescription, etResumeFullName, etResumeEmail, etResumePhone;
    private TextView tvPreviewName, tvPreviewContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_builder);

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
    }
}