package com.simdev.hexagonal.presentation;

import com.simdev.hexagonal.application.TaskPorts;
import com.simdev.hexagonal.domain.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Adaptateur d'entrée : il ne décide rien, il traduit HTTP en appels aux ports
// (application.TaskPorts). La logique reste dans le service, jamais ici.
@RestController
@RequestMapping("/tasks")
public class TaskControllers {

    private final TaskPorts tasks;

    public TaskControllers(TaskPorts tasks) {
        this.tasks = tasks;
    }

    @GetMapping("/")
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(tasks.getAllTasks());
    }

    @PostMapping("/")
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task created = tasks.createTask(task.getName(), task.getDescription());
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable String id) {
        return tasks.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {
        tasks.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
