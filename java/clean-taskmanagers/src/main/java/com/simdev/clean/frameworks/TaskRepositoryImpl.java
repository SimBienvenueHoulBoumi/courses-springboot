package com.simdev.clean.frameworks;

import com.simdev.clean.entities.Task;
import com.simdev.clean.interfaces.TaskRepositoryPort;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class TaskRepositoryImpl implements TaskRepositoryPort {

    // Dans une vraie application, ce dépôt étendrait JpaRepository.
    // Ici, le stockage est simulé en mémoire.
    private final Map<String, Task> tasks = new HashMap<>();

    @Override
    public Task save(Task task) {
        String id = task.getId();
        if (id == null || id.isEmpty()) {
            id = "task-" + System.currentTimeMillis();
            task.setId(id);
        }
        tasks.put(id, task);
        return task;
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public Optional<Task> findByName(String name) {
        return tasks.values().stream().filter(t -> t.getName().equals(name)).findFirst();
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public void deleteById(String id) {
        tasks.remove(id);
    }

    @Override
    public boolean existsById(String id) {
        return tasks.containsKey(id);
    }
}
