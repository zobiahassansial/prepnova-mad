package com.example.prepnova_mad;

import java.util.HashMap;
import java.util.Map;

public class StudyTask {

    private String id;
    private String title;
    private String subject;
    private String date;
    private boolean completed;
    private String userId;

    public StudyTask() {
        // Required empty constructor for Firestore
    }

    public StudyTask(String id, String title, String subject, String date, boolean completed, String userId) {
        this.id = id;
        this.title = title;
        this.subject = subject;
        this.date = date;
        this.completed = completed;
        this.userId = userId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("title", title);
        map.put("subject", subject);
        map.put("date", date);
        map.put("completed", completed);
        map.put("userId", userId);
        return map;
    }
}