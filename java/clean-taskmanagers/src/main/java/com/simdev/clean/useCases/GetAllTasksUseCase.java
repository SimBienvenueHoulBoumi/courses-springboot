package com.simdev.clean.useCases;

import com.simdev.clean.entities.Task;
import com.simdev.clean.interfaces.TaskRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetAllTasksUseCase {

    private final TaskRepositoryPort taskRepository;

    public GetAllTasksUseCase(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> execute() {
        return taskRepository.findAll().stream().collect(java.util.stream.Collectors.toList());
    }
}
