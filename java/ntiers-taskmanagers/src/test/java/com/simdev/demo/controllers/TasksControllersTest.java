package com.simdev.demo.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.simdev.demo.models.Tasks;
import com.simdev.demo.record.TasksDto;
import com.simdev.demo.services.TasksServices;

class TasksControllersTest {

    @Mock
    private TasksServices tasksServices;

    private TasksControllers controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new TasksControllers(tasksServices);
    }

    @Test
    void getAllTasksShouldReturnListOfTasks() {
        Tasks task = new Tasks();
        task.setId("task-1");
        task.setName("Ma tâche");
        task.setDescription("Description");

        when(tasksServices.getAllTasks()).thenReturn(List.of(task));

        ResponseEntity<List<Tasks>> response = controller.getAllTasks();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
        assertThat(response.getBody().get(0).getName()).isEqualTo("Ma tâche");
    }

    @Test
    void createTaskShouldReturnCreatedTask() {
        TasksDto dto = new TasksDto("Nouvelle tâche", "Description");
        Tasks created = new Tasks();
        created.setId("task-1");
        created.setName("Nouvelle tâche");
        created.setDescription("Description");

        when(tasksServices.createTask(any(TasksDto.class))).thenReturn(created);

        ResponseEntity<Tasks> response = controller.createTask(dto);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Nouvelle tâche");
    }

    @Test
    void getTaskByIdShouldReturnTaskWhenFound() {
        Tasks task = new Tasks();
        task.setId("task-1");
        task.setName("Ma tâche");

        when(tasksServices.getTaskById("task-1")).thenReturn(Optional.of(task));

        ResponseEntity<Tasks> response = controller.getTaskById("task-1");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo("task-1");
    }

    @Test
    void getTaskByIdShouldReturnNotFoundWhenNotFound() {
        when(tasksServices.getTaskById(anyString())).thenReturn(Optional.empty());

        ResponseEntity<Tasks> response = controller.getTaskById("inconnu");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void deleteTaskShouldReturnNoContent() {
        doNothing().when(tasksServices).deleteOneTask(anyString());

        ResponseEntity<Void> response = controller.deleteTask("task-1");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }
}
