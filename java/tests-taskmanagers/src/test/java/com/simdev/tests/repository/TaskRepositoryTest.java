package com.simdev.tests.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.simdev.tests.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

/**
 * TEST DE SLICE JPA : @DataJpaTest charge uniquement la couche persistance (entités, repositories,
 * base H2 en mémoire). Chaque test est annulé à la fin (rollback).
 */
@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void savedTaskGetsGeneratedId() {
        Task saved = taskRepository.save(new Task("Lire", "Un chapitre"));

        assertThat(saved.getId()).isNotBlank();
    }

    @Test
    void findByNameReturnsTheMatchingTask() {
        taskRepository.save(new Task("Courses", "Lait et oeufs"));

        assertThat(taskRepository.findByName("Courses")).isPresent().hasValueSatisfying(
                task -> assertThat(task.getDescription()).isEqualTo("Lait et oeufs"));
    }

    @Test
    void findByNameReturnsEmptyWhenNoTaskMatches() {
        assertThat(taskRepository.findByName("Absente")).isEmpty();
    }
}
