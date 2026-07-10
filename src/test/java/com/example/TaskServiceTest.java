package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    @Test
    void testAddTask() {

        TaskRepository repository = mock(TaskRepository.class);
        TaskService service = new TaskService(repository);

        service.addTask("Belajar Mockito");

        verify(repository, times(1)).addTask(any(Task.class));
    }

    @Test
    void testEditTask() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.editTask(1, "Belajar Mockito");

        assertEquals("Belajar Mockito", tasks.get(0).getTitle());

        verify(repository).updateTask(eq(0), any(Task.class));
    }

    @Test
    void testDeleteTask() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.deleteTask(1);

        verify(repository).deleteTask(0);
    }

    @Test
    void testCompleteTask() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.completeTask(1);

        assertEquals(true, tasks.get(0).isCompleted());

        verify(repository).updateTask(eq(0), any(Task.class));
    }

    @Test
    void testViewTasksEmpty() {

        TaskRepository repository = mock(TaskRepository.class);

        when(repository.getAllTasks()).thenReturn(new ArrayList<>());

        TaskService service = new TaskService(repository);

        service.viewTasks();

        verify(repository).getAllTasks();
    }

    @Test
    void testViewTasksNotEmpty() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.viewTasks();

        verify(repository).getAllTasks();
    }

    @Test
    void testEditTaskNotFound() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.editTask(99, "Mockito");

        verify(repository, never()).updateTask(anyInt(), any(Task.class));
    }

    @Test
    void testDeleteTaskNotFound() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.deleteTask(99);

        verify(repository, never()).deleteTask(anyInt());
    }

    @Test
    void testCompleteTaskNotFound() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        service.completeTask(99);

        verify(repository, never()).updateTask(anyInt(), any(Task.class));
    }

    @Test
    void testGetTasks() {

        TaskRepository repository = mock(TaskRepository.class);

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Belajar Java"));

        when(repository.getAllTasks()).thenReturn(tasks);

        TaskService service = new TaskService(repository);

        assertEquals(1, service.getTasks().size());
    }
}