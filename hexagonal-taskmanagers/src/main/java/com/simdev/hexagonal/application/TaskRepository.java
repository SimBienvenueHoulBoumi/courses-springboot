package com.simdev.hexagonal.application;

import com.simdev.hexagonal.domain.Task;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(String id);
    Optional<Task> findByName(String name);
    void deleteById(String id);
}
