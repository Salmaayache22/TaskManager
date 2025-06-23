package com.example.taskmanager;

public class Task {
    private int id;
    private String title;
    private boolean isDone;

    public Task(int id, String title, boolean isDone) {
        this.id = id;
        this.title = title;
        this.isDone = isDone;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return isDone; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDone(boolean done) { isDone = done; }
}
