package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        ImageView imgGlideAvatar = view.findViewById(R.id.imgGlideAvatar);
        TextView tvFragHomeWelcome = view.findViewById(R.id.tvFragHomeWelcome);

        Button btnFragResume = view.findViewById(R.id.btnFragResume);
        Button btnFragPlanner = view.findViewById(R.id.btnFragPlanner);
        Button btnFragFlashcards = view.findViewById(R.id.btnFragFlashcards);
        Button btnFragInterview = view.findViewById(R.id.btnFragInterview);
        Button btnFragSummarizer = view.findViewById(R.id.btnFragSummarizer);
        Button btnFragScanner = view.findViewById(R.id.btnFragScanner);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null && user.getEmail() != null) {
            tvFragHomeWelcome.setText("Welcome, " + user.getEmail().split("@")[0] + "! ✨");
        }

        // Requirement 11: Glide for loading an online image while preserving local drawables
        String onlineAvatarUrl = "https://raw.githubusercontent.com/google/material-design-icons/master/png/social/person/materialiconssharp/48dp/2x/baseline_person_white_48dp.png";
        Glide.with(this)
                .load(onlineAvatarUrl)
                .placeholder(R.drawable.ic_brain)
                .error(R.drawable.ic_brain)
                .into(imgGlideAvatar);

        // Module Button Listeners
        btnFragResume.setOnClickListener(v -> startActivity(new Intent(requireActivity(), ResumeBuilderActivity.class)));
        btnFragPlanner.setOnClickListener(v -> startActivity(new Intent(requireActivity(), StudyPlannerActivity.class)));
        btnFragFlashcards.setOnClickListener(v -> startActivity(new Intent(requireActivity(), FlashcardsActivity.class)));
        btnFragInterview.setOnClickListener(v -> startActivity(new Intent(requireActivity(), InterviewPrepActivity.class)));
        btnFragSummarizer.setOnClickListener(v -> startActivity(new Intent(requireActivity(), NoteSummarizerActivity.class)));
        btnFragScanner.setOnClickListener(v -> startActivity(new Intent(requireActivity(), DocScannerActivity.class)));

        return view;
    }
}