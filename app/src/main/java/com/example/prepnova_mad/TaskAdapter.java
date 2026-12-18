package com.example.prepnova_mad;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface OnTaskClickListener {
        void onTaskClick(StudyTask task);
        void onEditClick(StudyTask task);
        void onDeleteClick(StudyTask task);
        void onToggleCompleted(StudyTask task, boolean isCompleted);
    }

    private final Context context;
    private List<StudyTask> taskList;
    private final OnTaskClickListener listener;

    public TaskAdapter(Context context, List<StudyTask> taskList, OnTaskClickListener listener) {
        this.context = context;
        this.taskList = taskList;
        this.listener = listener;
    }

    public void updateTasks(List<StudyTask> newTasks) {
        this.taskList = newTasks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        StudyTask task = taskList.get(position);

        holder.tvTaskTitle.setText(task.getTitle());
        holder.tvTaskSubject.setText(task.getSubject());
        holder.tvTaskDate.setText("Due: " + task.getDate());

        holder.cbTaskCompleted.setOnCheckedChangeListener(null);
        holder.cbTaskCompleted.setChecked(task.isCompleted());

        if (task.isCompleted()) {
            holder.tvTaskTitle.setPaintFlags(holder.tvTaskTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            holder.tvTaskTitle.setPaintFlags(holder.tvTaskTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        holder.cbTaskCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                listener.onToggleCompleted(task, isChecked);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onTaskClick(task);
        });

        holder.btnEditTask.setOnClickListener(v -> {
            if (listener != null) listener.onEditClick(task);
        });

        holder.btnDeleteTask.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteClick(task);
        });
    }

    @Override
    public int getItemCount() {
        return taskList != null ? taskList.size() : 0;
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbTaskCompleted;
        TextView tvTaskTitle, tvTaskSubject, tvTaskDate;
        ImageView btnEditTask, btnDeleteTask;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            cbTaskCompleted = itemView.findViewById(R.id.cbTaskCompleted);
            tvTaskTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvTaskSubject = itemView.findViewById(R.id.tvTaskSubject);
            tvTaskDate = itemView.findViewById(R.id.tvTaskDate);
            btnEditTask = itemView.findViewById(R.id.btnEditTask);
            btnDeleteTask = itemView.findViewById(R.id.btnDeleteTask);
        }
    }
}