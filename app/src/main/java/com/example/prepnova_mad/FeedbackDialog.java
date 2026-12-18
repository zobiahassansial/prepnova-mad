package com.example.prepnova_mad;

import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class FeedbackDialog {

    public static void show(Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Submit App Feedback");

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 20);

        final RatingBar ratingBar = new RatingBar(context);
        ratingBar.setNumStars(5);
        ratingBar.setStepSize(1.0f);
        ratingBar.setRating(5.0f);

        final EditText etComments = new EditText(context);
        etComments.setHint("Enter your thoughts or suggestions...");

        layout.addView(ratingBar);
        layout.addView(etComments);
        builder.setView(layout);

        builder.setPositiveButton("Submit Feedback", (dialog, which) -> {
            String comments = etComments.getText().toString().trim();
            float rating = ratingBar.getRating();

            if (TextUtils.isEmpty(comments)) {
                Toast.makeText(context, "Please enter feedback comments.", Toast.LENGTH_SHORT).show();
                return;
            }

            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            String userId = user != null ? user.getUid() : "anonymous";
            String userEmail = user != null ? user.getEmail() : "anonymous@prepnova.com";

            Map<String, Object> feedbackMap = new HashMap<>();
            feedbackMap.put("userId", userId);
            feedbackMap.put("email", userEmail);
            feedbackMap.put("rating", rating);
            feedbackMap.put("comments", comments);
            feedbackMap.put("timestamp", System.currentTimeMillis());

            try {
                DatabaseReference ref = FirebaseDatabase.getInstance().getReference("student_feedback");
                ref.push().setValue(feedbackMap)
                        .addOnSuccessListener(aVoid -> Toast.makeText(context, "Thank you! Feedback saved to Realtime Database.", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e -> Toast.makeText(context, "Realtime DB Error: " + e.getMessage(), Toast.LENGTH_LONG).show());
            } catch (Exception e) {
                Toast.makeText(context, "Feedback recorded!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}