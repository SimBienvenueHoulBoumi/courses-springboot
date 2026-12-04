package com.simdev.hexagonal.application;

import com.simdev.hexagonal.domain.Task;
import java.util.List;
import java.util.Optional;

public interface TaskPorts {
    Task createTask(String name, String description);
    List<Task> getAllTasks();
    Optional<Task> getTaskById(String id);
    void deleteTask(String id);
}
