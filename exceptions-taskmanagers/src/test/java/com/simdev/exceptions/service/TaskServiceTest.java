package com.simdev.exceptions.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.simdev.exceptions.exception.DuplicateTaskException;
import com.simdev.exceptions.exception.TaskNotFoundException;
import com.simdev.exceptions.model.Task;
import org.junit.jupiter.api.Test;

/**
 * TEST UNITAIRE : pas de Spring, pas de HTTP. On vérifie uniquement que le service lève les bonnes
 * exceptions métier.
 */
class TaskServiceTest {

    private final TaskService taskService = new TaskService();

    @Test
    void createTaskReturnsTaskWithId() {
        Task task = taskService.createTask("Acheter du pain", "Boulangerie");

        assertThat(task.id()).isNotBlank();
        assertThat(task.name()).isEqualTo("Acheter du pain");
    }

    @Test
    void createTaskThrowsDuplicateWhenNameAlreadyExists() {
        taskService.createTask("Doublon", "Première");

        assertThatThrownBy(() -> taskService.createTask("Doublon", "Seconde"))
                .isInstanceOf(DuplicateTaskException.class).hasMessageContaining("Doublon");
    }

    @Test
    void getTaskByIdThrowsNotFoundWhenMissing() {
        assertThatThrownBy(() -> taskService.getTaskById("absent"))
                .isInstanceOf(TaskNotFoundException.class).hasMessageContaining("absent");
    }

    @Test
    void deleteTaskThrowsNotFoundWhenMissing() {
        assertThatThrownBy(() -> taskService.deleteTask("absent"))
                .isInstanceOf(TaskNotFoundException.class);
    }
}
