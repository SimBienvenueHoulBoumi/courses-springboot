package com.simdev.hexagonal.infrastructure;

import com.simdev.hexagonal.domain.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class TaskRepositoryAdapter {

    private final Map<String, Task> tasks = new HashMap<>();

    public Task save(Task task) {
        String id = task.getId();
        if (id == null || id.isEmpty()) {
            id = "task-" + System.currentTimeMillis();
            task.setId(id);
        }
        tasks.put(id, task);
        return task;
    }

    public Optional<Task> findById(String id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Optional<Task> findByName(String name) {
        return tasks.values().stream().filter(t -> t.getName().equals(name)).findFirst();
    }
}
