package com.simdev.tests.repository;

import com.simdev.tests.model.Task;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, String> {

    Optional<Task> findByName(String name);
}
