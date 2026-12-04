package com.simdev.modular.application;

import com.simdev.modular.domain.Task;
import com.simdev.modular.infrastructure.TaskRepositoryPort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepositoryPort taskRepository;

    public TaskService(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(String name, String description) {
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

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(String id) {
        return taskRepository.findById(id);
    }

    public void deleteTask(String id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Task does not exist");
        }
    }
}
