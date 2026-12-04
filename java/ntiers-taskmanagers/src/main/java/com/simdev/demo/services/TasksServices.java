package com.simdev.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.simdev.demo.models.Tasks;
import com.simdev.demo.repository.TasksRepository;
import com.simdev.demo.exceptions.DomainException;

import com.simdev.demo.record.TasksDto;

@Service
public class TasksServices {

    private TasksRepository tasksRepository;

    public TasksServices(TasksRepository tasksRepository) {
        this.tasksRepository = tasksRepository;
    }

    public List<Tasks> getAllTasks() {
        return this.tasksRepository.findAll();
    }

    public Optional<Tasks> getTaskById(String id) {
        return this.tasksRepository.findById(id);
    }

    public Tasks createTask(TasksDto task) {

        if (task == null || task.name() == null || task.name().isBlank()) {
            throw new DomainException(HttpStatus.BAD_REQUEST, "Le nom ne peux pas être vide");
        }

        if (task == null || task.description() == null || task.description().isBlank()) {
            throw new DomainException(HttpStatus.BAD_REQUEST,
                    "La description ne peux pas être vide");
        }

        if (this.tasksRepository.findByName(task.name()).isPresent()) {
            throw new DomainException(HttpStatus.BAD_REQUEST, "La tâche existe déjà");
        }

        Tasks tasks = new Tasks();

        tasks.setName(task.name());
        tasks.setDescription(task.description());

        return this.tasksRepository.save(tasks);
    }

    public void deleteOneTask(String id) {
        if (this.tasksRepository.existsById(id)) {
            this.tasksRepository.deleteById(id);
        } else {
            throw new DomainException(HttpStatus.NOT_FOUND, "Task does not exist");
        }
    }

}
