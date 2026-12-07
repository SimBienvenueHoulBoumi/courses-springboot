package com.simdev.hexagonal.infrastructure;

import com.simdev.hexagonal.application.TaskRepository;
import com.simdev.hexagonal.domain.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Component;

/**
 * Adaptateur de sortie : implémente le port {@link TaskRepository} en mémoire.
 * Un identifiant aléatoire (UUID) évite les collisions quand deux tâches sont
 * créées dans la même milliseconde.
 */
@Component
public class TaskRepositoryAdapter implements TaskRepository {

    private final Map<String, Task> tasks = new HashMap<>();

    @Override
    public Task save(Task task) {
        String id = task.getId();
        if (id == null || id.isEmpty()) {
            id = "task-" + UUID.randomUUID();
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
    public void deleteById(String id) {
        tasks.remove(id);
    }
}
