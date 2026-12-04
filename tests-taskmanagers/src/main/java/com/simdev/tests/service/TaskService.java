package com.simdev.tests.service;

import com.simdev.tests.model.Task;
import com.simdev.tests.repository.TaskRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Logique métier : valide les entrées et vérifie les doublons avant de persister. Les dépendances
 * sont passées par le constructeur, ce qui permet de les remplacer par des mocks.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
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
        return taskRepository.save(new Task(name, description));
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(String id) {
        return taskRepository.findById(id);
    }

    /** @return true si la tâche existait et a été supprimée, false sinon. */
    public boolean deleteTask(String id) {
        if (!taskRepository.existsById(id)) {
            return false;
        }
        taskRepository.deleteById(id);
        return true;
    }
}
