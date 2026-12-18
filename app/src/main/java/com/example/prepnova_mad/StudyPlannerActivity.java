package com.example.prepnova_mad;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class StudyPlannerActivity extends AppCompatActivity implements TaskAdapter.OnTaskClickListener {

    private Button btnCalendarView, btnStudyTimer, btnAiGenerateSchedule, btnAddTask;
    private EditText etSearchTask;
    private TextView tvEmptyTasks;
    private RecyclerView rvStudyTasks;
    private TaskAdapter taskAdapter;
    private List<StudyTask> allTaskList = new ArrayList<>();
    private List<StudyTask> filteredTaskList = new ArrayList<>();

    private CountDownTimer timer;
    private boolean isTimerRunning = false;
    private String currentUserId = "";
    private ListenerRegistration firestoreListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_planner);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            currentUserId = user.getUid();
        }

        // Bind UI Elements
        btnCalendarView = findViewById(R.id.btnCalendarView);
        btnStudyTimer = findViewById(R.id.btnStudyTimer);
        btnAiGenerateSchedule = findViewById(R.id.btnAiGenerateSchedule);
        btnAddTask = findViewById(R.id.btnAddTask);
        etSearchTask = findViewById(R.id.etSearchTask);
        tvEmptyTasks = findViewById(R.id.tvEmptyTasks);
        rvStudyTasks = findViewById(R.id.rvStudyTasks);

        // RecyclerView & Adapter Setup
        rvStudyTasks.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(this, filteredTaskList, this);
        rvStudyTasks.setAdapter(taskAdapter);

        // Add Task Button
        btnAddTask.setOnClickListener(v -> showAddTaskDialog(null));

        // Date Picker Selection
        btnCalendarView.setOnClickListener(v -> showDatePicker());

        // Study Timer
        btnStudyTimer.setOnClickListener(v -> toggleStudyTimer());

        // AI Schedule Generation
        btnAiGenerateSchedule.setOnClickListener(v -> generateScheduleWithAI());

        // Search/Filter TextWatcher
        etSearchTask.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterTasks(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!currentUserId.isEmpty()) {
            attachRealtimeFirestoreListener();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (firestoreListener != null) {
            firestoreListener.remove();
        }
    }

    private void attachRealtimeFirestoreListener() {
        firestoreListener = Database.db.collection("study_tasks")
                .whereEqualTo("userId", currentUserId)
                .addSnapshotListener((querySnap, error) -> {
                    if (error != null) {
                        Toast.makeText(StudyPlannerActivity.this, "Error listening for task updates: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (querySnap != null) {
                        allTaskList.clear();
                        for (QueryDocumentSnapshot doc : querySnap) {
                            StudyTask task = doc.toObject(StudyTask.class);
                            task.setId(doc.getId());
                            allTaskList.add(task);
                        }
                        filterTasks(etSearchTask.getText().toString());
                    }
                });
    }

    private void filterTasks(String query) {
        filteredTaskList.clear();
        String lowerQuery = query.toLowerCase().trim();

        for (StudyTask task : allTaskList) {
            if (task.getTitle().toLowerCase().contains(lowerQuery) || task.getSubject().toLowerCase().contains(lowerQuery)) {
                filteredTaskList.add(task);
            }
        }

        taskAdapter.updateTasks(filteredTaskList);

        if (filteredTaskList.isEmpty()) {
            tvEmptyTasks.setVisibility(View.VISIBLE);
            rvStudyTasks.setVisibility(View.GONE);
        } else {
            tvEmptyTasks.setVisibility(View.GONE);
            rvStudyTasks.setVisibility(View.VISIBLE);
        }
    }

    // Add & Pre-filled Edit Dialog
    private void showAddTaskDialog(StudyTask existingTask) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(existingTask == null ? "Add Study Task" : "Edit Study Task");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 20);

        final EditText etTitle = new EditText(this);
        etTitle.setHint("Task Title (e.g. Revision for Quiz)");
        if (existingTask != null) etTitle.setText(existingTask.getTitle());

        final EditText etSubject = new EditText(this);
        etSubject.setHint("Subject (e.g. CS02310 MAD)");
        if (existingTask != null) etSubject.setText(existingTask.getSubject());

        final EditText etDate = new EditText(this);
        etDate.setHint("Date (e.g. 15 Aug)");
        if (existingTask != null) etDate.setText(existingTask.getDate());
        else etDate.setText("Today");

        layout.addView(etTitle);
        layout.addView(etSubject);
        layout.addView(etDate);
        builder.setView(layout);

        builder.setPositiveButton(existingTask == null ? "Add Task" : "Save Changes", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String subject = etSubject.getText().toString().trim();
            String date = etDate.getText().toString().trim();

            if (TextUtils.isEmpty(title)) {
                Toast.makeText(StudyPlannerActivity.this, "Task title is required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (TextUtils.isEmpty(subject)) {
                Toast.makeText(StudyPlannerActivity.this, "Subject is required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (existingTask == null) {
                // Create New Task in Firestore
                String docId = Database.db.collection("study_tasks").document().getId();
                StudyTask newTask = new StudyTask(docId, title, subject, date, false, currentUserId);
                Database.db.collection("study_tasks").document(docId).set(newTask.toMap())
                        .addOnSuccessListener(aVoid -> Toast.makeText(StudyPlannerActivity.this, "Task added successfully!", Toast.LENGTH_SHORT).show());
            } else {
                // Update Existing Task in Firestore
                existingTask.setTitle(title);
                existingTask.setSubject(subject);
                existingTask.setDate(date);
                Database.db.collection("study_tasks").document(existingTask.getId()).update(existingTask.toMap())
                        .addOnSuccessListener(aVoid -> Toast.makeText(StudyPlannerActivity.this, "Task updated successfully!", Toast.LENGTH_SHORT).show());
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    // Detail Activity (Lab 8 Intent putExtra / getStringExtra)
    @Override
    public void onTaskClick(StudyTask task) {
        Intent intent = new Intent(StudyPlannerActivity.this, TaskDetailActivity.class);
        intent.putExtra("TASK_TITLE", task.getTitle());
        intent.putExtra("TASK_SUBJECT", task.getSubject());
        intent.putExtra("TASK_DATE", task.getDate());
        startActivity(intent);
    }

    @Override
    public void onEditClick(StudyTask task) {
        showAddTaskDialog(task);
    }

    // Delete Confirmation AlertDialog
    @Override
    public void onDeleteClick(StudyTask task) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Task")
                .setMessage("Are you sure you want to delete '" + task.getTitle() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    Database.db.collection("study_tasks").document(task.getId()).delete()
                            .addOnSuccessListener(aVoid -> Toast.makeText(StudyPlannerActivity.this, "Task deleted!", Toast.LENGTH_SHORT).show());
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onToggleCompleted(StudyTask task, boolean isCompleted) {
        task.setCompleted(isCompleted);
        Database.db.collection("study_tasks").document(task.getId()).update("completed", isCompleted)
                .addOnSuccessListener(aVoid -> Toast.makeText(StudyPlannerActivity.this, isCompleted ? "Task marked complete!" : "Task pending", Toast.LENGTH_SHORT).show());
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
            btnCalendarView.setText("📅 " + selectedDate);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void toggleStudyTimer() {
        if (isTimerRunning) {
            if (timer != null) timer.cancel();
            isTimerRunning = false;
            btnStudyTimer.setText("⏱ Timer");
            Toast.makeText(this, "Timer Paused", Toast.LENGTH_SHORT).show();
        } else {
            isTimerRunning = true;
            timer = new CountDownTimer(25 * 60 * 1000, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    long minutes = (millisUntilFinished / 1000) / 60;
                    long seconds = (millisUntilFinished / 1000) % 60;
                    btnStudyTimer.setText(String.format(Locale.getDefault(), "⏱ %02d:%02d", minutes, seconds));
                }

                @Override
                public void onFinish() {
                    isTimerRunning = false;
                    btnStudyTimer.setText("⏱ Done!");
                    Toast.makeText(StudyPlannerActivity.this, "Study session completed! Great job!", Toast.LENGTH_LONG).show();
                }
            }.start();
        }
    }

    private void generateScheduleWithAI() {
        Toast.makeText(this, "AI generation will be available soon.", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) timer.cancel();
    }
}