package com.example;

import java.util.List;

public class TaskService {

    private TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // Tambah Task
    public void addTask(String title) {
        Task task = new Task(title);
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

        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(newTitle);
                repository.updateTask(task);
                System.out.println("Task berhasil diubah.");
                return;
            }
        }

        System.out.println("Task tidak ditemukan.");
    }

    // Hapus Task
    public void deleteTask(int id) {
        List<Task> tasks = repository.getAllTasks();

        for (Task task : tasks) {
            if (task.getId() == id) {
                repository.deleteTask(id);
                System.out.println("Task berhasil dihapus.");
                return;
            }
        }

        System.out.println("Task tidak ditemukan.");
    }

    // Tandai Selesai
    public void completeTask(int id) {
        List<Task> tasks = repository.getAllTasks();

        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                repository.updateTask(task);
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