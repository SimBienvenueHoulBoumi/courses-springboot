package com.simdev.clean.useCases;

import com.simdev.clean.entities.Task;
import com.simdev.clean.interfaces.TaskRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class DeleteTaskUseCase {

    private final TaskRepositoryPort taskRepository;

    public DeleteTaskUseCase(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void execute(String id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Task does not exist");
        }
    }
}
