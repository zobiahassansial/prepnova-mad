package com.example.prepnova_mad;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PlannerFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_planner_tab, container, false);

        Button btnOpenFullPlanner = view.findViewById(R.id.btnOpenFullPlanner);
        btnOpenFullPlanner.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), StudyPlannerActivity.class);
            startActivity(intent);
        });

        return view;
    }
}