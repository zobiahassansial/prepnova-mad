package com.example.prepnova_mad;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class DocScannerActivity extends AppCompatActivity {

    private Button btnUploadFile, btnMergePdf;
    private static final int REQUEST_PICK_IMAGE = 301;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doc_scanner);

        // Bind UI Elements
        btnUploadFile = findViewById(R.id.btnUploadFile);
        btnMergePdf = findViewById(R.id.btnMergePdf);

        // Upload Image / Preview Selection
        btnUploadFile.setOnClickListener(v -> pickImageForPreview());

        btnMergePdf.setOnClickListener(v -> Toast.makeText(DocScannerActivity.this, "Document Image Preview Active.", Toast.LENGTH_SHORT).show());
    }

    private void pickImageForPreview() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, REQUEST_PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            if (imageUri != null) {
                Toast.makeText(this, "Document image selected successfully!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}