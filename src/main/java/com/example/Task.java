package com.example;

public class Task {

    private int id;
    private String title;
    private boolean completed;

    // Untuk mengambil data dari database
    public Task(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    // Untuk menambah task baru
    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return id + ". " + title + " [" + (completed ? "Selesai" : "Belum Selesai") + "]";
    }
}