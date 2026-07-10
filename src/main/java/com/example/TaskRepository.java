package com.example;

import java.util.List;

public interface TaskRepository {

    List<Task> getAllTasks();

    void addTask(Task task);

    void deleteTask(int index);

    void updateTask(int index, Task task);

}