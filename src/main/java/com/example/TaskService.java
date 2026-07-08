package com.example;

import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Tambah Task
    public void addTask(String title) {
        Task task = new Task(nextId++, title);
        tasks.add(task);
        System.out.println("Task berhasil ditambahkan.");
    }

    // Lihat Semua Task
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Belum ada task.");
            return;
        }

        System.out.println("\n===== DAFTAR TASK =====");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // Edit Task
    public void editTask(int id, String newTitle) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(newTitle);
                System.out.println("Task berhasil diubah.");
                return;
            }
        }
        System.out.println("Task tidak ditemukan.");
    }

    // Hapus Task
    public void deleteTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                System.out.println("Task berhasil dihapus.");
                return;
            }
        }
        System.out.println("Task tidak ditemukan.");
    }

    // Tandai Selesai
    public void completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                System.out.println("Task selesai.");
                return;
            }
        }
        System.out.println("Task tidak ditemukan.");
    }

    // Getter untuk keperluan Unit Test
    public List<Task> getTasks() {
        return tasks;
    }
}