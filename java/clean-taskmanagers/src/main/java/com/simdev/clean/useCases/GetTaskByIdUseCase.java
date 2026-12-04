package com.simdev.clean.useCases;

import com.simdev.clean.entities.Task;
import com.simdev.clean.interfaces.TaskRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetTaskByIdUseCase {

    private final TaskRepositoryPort taskRepository;

    public GetTaskByIdUseCase(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Optional<Task> execute(String id) {
        return taskRepository.findById(id);
    }
}
