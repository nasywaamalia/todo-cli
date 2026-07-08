package com.example;

public class Task {

    private int id;
    private String title;
    private boolean completed;

    // Constructor
    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setter
    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        String status = completed ? "Selesai" : "Belum Selesai";
        return id + ". " + title + " [" + status + "]";
    }
}