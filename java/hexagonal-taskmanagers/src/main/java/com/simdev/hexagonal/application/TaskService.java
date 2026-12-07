package com.simdev.hexagonal.application;

import com.simdev.hexagonal.domain.Task;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

// Sans cette annotation, Spring ne peut pas injecter TaskPorts dans le contrôleur.
@Service
public class TaskService implements TaskPorts {

    @Override
    public Task createTask(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("La description ne peut pas être vide");
        }
        return null;
    }

    @Override
    public List<Task> getAllTasks() {
        return java.util.Collections.emptyList();
    }

    @Override
    public Optional<Task> getTaskById(String id) {
        return Optional.empty();
    }

    @Override
    public void deleteTask(String id) {
        // no-op
    }
}
