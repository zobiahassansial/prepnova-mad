package com.example.prepnova_mad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TaskDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        TextView tvDetailTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDetailSubject = findViewById(R.id.tvDetailSubject);
        TextView tvDetailDate = findViewById(R.id.tvDetailDate);
        Button btnBackToList = findViewById(R.id.btnBackToList);

        // Lab 8: Intent data passing using getStringExtra()
        String title = getIntent().getStringExtra("TASK_TITLE");
        String subject = getIntent().getStringExtra("TASK_SUBJECT");
        String date = getIntent().getStringExtra("TASK_DATE");

        if (title != null) tvDetailTitle.setText(title);
        if (subject != null) tvDetailSubject.setText(subject);
        if (date != null) tvDetailDate.setText(date);

        btnBackToList.setOnClickListener(v -> finish());
    }
}