package com.simdev.clean.useCases;

import com.simdev.clean.entities.Task;
import com.simdev.clean.interfaces.TaskRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class CreateTaskUseCase {

    private final TaskRepositoryPort taskRepository;

    public CreateTaskUseCase(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task execute(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("La description ne peut pas être vide");
        }

        if (taskRepository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("La tâche existe déjà");
        }

        Task task = new Task(name, description);
        return taskRepository.save(task);
    }
}
