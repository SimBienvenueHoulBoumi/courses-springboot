package com.simdev.exceptions.service;

import com.simdev.exceptions.exception.DuplicateTaskException;
import com.simdev.exceptions.exception.TaskNotFoundException;
import com.simdev.exceptions.model.Task;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/** Le service lève des exceptions métier. Il ne sait rien du HTTP. */
@Service
public class TaskService {

    private final Map<String, Task> tasks = new ConcurrentHashMap<>();

    public Task createTask(String name, String description) {
        boolean exists = tasks.values().stream().anyMatch(t -> t.name().equals(name));
        if (exists) {
            throw new DuplicateTaskException(name);
        }
        Task task = new Task(UUID.randomUUID().toString(), name, description);
        tasks.put(task.id(), task);
        return task;
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks.values());
    }

    public Task getTaskById(String id) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }
        return task;
    }

    public void deleteTask(String id) {
        if (tasks.remove(id) == null) {
            throw new TaskNotFoundException(id);
        }
    }
}
