package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DocScannerActivity extends AppCompatActivity {

    private Button btnUploadFile, btnMergePdf;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doc_scanner);

        // Bind UI Elements
        btnUploadFile = findViewById(R.id.btnUploadFile);
        btnMergePdf = findViewById(R.id.btnMergePdf);
    }
}