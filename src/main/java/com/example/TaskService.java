package com.example;

import java.util.List;

public class TaskService {

    private TaskRepository repository;
    private int nextId = 1;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // Tambah Task
    public void addTask(String title) {
        Task task = new Task(nextId++, title);
        repository.addTask(task);
        System.out.println("Task berhasil ditambahkan.");
    }

    // Lihat Semua Task
    public void viewTasks() {
        List<Task> tasks = repository.getAllTasks();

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
        List<Task> tasks = repository.getAllTasks();

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);

            if (task.getId() == id) {
                task.setTitle(newTitle);
                repository.updateTask(i, task);
                System.out.println("Task berhasil diubah.");
                return;
            }
        }

        System.out.println("Task tidak ditemukan.");
    }

    // Hapus Task
    public void deleteTask(int id) {
        List<Task> tasks = repository.getAllTasks();

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                repository.deleteTask(i);
                System.out.println("Task berhasil dihapus.");
                return;
            }
        }

        System.out.println("Task tidak ditemukan.");
    }

    // Tandai Selesai
    public void completeTask(int id) {
        List<Task> tasks = repository.getAllTasks();

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);

            if (task.getId() == id) {
                task.setCompleted(true);
                repository.updateTask(i, task);
                System.out.println("Task selesai.");
                return;
            }
        }

        System.out.println("Task tidak ditemukan.");
    }

    // Getter untuk Unit Test
    public List<Task> getTasks() {
        return repository.getAllTasks();
    }
}