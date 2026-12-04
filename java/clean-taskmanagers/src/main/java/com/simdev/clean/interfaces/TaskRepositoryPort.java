package com.simdev.clean.interfaces;

import com.simdev.clean.entities.Task;
import java.util.List;
import java.util.Optional;

public interface TaskRepositoryPort {

    Task save(Task task);
    Optional<Task> findById(String id);
    Optional<Task> findByName(String name);
    List<Task> findAll();
    void deleteById(String id);
    boolean existsById(String id);
}
