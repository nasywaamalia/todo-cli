package com.example;

import java.util.List;

public interface TaskRepository {

    List<Task> getAllTasks();

    void addTask(Task task);

    void updateTask(Task task);

    void deleteTask(int id);

}