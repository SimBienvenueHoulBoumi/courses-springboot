package com.simdev.hexagonal;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.simdev.hexagonal.application.TaskService;
import org.junit.jupiter.api.Test;

class TaskServiceTest {

    @Test
    void createTaskRejectsBlankName() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> service.createTask(" ", "Description"));
    }

    @Test
    void createTaskRejectsBlankDescription() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> service.createTask("Nom", ""));
    }
}
