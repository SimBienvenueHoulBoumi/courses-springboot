package com.simdev.modular.infrastructure;

import com.simdev.modular.domain.Task;
import java.util.List;
import java.util.Optional;

/** Port de persistance des tâches, implémenté par l'infrastructure. */
public interface TaskRepositoryPort {

    Task save(Task task);

    Optional<Task> findById(String id);

    Optional<Task> findByName(String name);

    List<Task> findAll();

    void deleteById(String id);

    boolean existsById(String id);
}
