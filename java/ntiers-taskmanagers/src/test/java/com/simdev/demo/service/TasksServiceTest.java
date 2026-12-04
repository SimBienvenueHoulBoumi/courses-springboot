package com.simdev.demo.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.simdev.demo.models.Tasks;
import com.simdev.demo.record.TasksDto;
import com.simdev.demo.exceptions.DomainException;
import com.simdev.demo.repository.TasksRepository;
import com.simdev.demo.services.TasksServices;

@ExtendWith(MockitoExtension.class)
public class TasksServiceTest {

    @Mock
    private TasksRepository tasksRepository;

    @InjectMocks
    private TasksServices tasksService;

    @Test
    void shouldCreateTaskWithValidNameAndDescription() {
        when(tasksRepository.save(any(Tasks.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TasksDto newTask = new TasksDto("écrire un test", "ajouter la description");

        Tasks created = tasksService.createTask(newTask);

        assertThat(created.getName()).isEqualTo("écrire un test");
        assertThat(created.getDescription()).isEqualTo("ajouter la description");

        verify(tasksRepository).save(any(Tasks.class));
    }

    @Test
    void shouldThrowWhenTaskIsNull() {
        assertThatThrownBy(() -> tasksService.createTask(null)).isInstanceOf(DomainException.class);
    }

    @Test
    void shouldThrowWhenTaskNameIsBlank() {
        TasksDto task = new TasksDto("", "ajouter la description");

        assertThatThrownBy(() -> tasksService.createTask(task)).isInstanceOf(DomainException.class);
    }

    @Test
    void shouldThrowWhenTaskDescriptionIsBlank() {
        TasksDto task = new TasksDto("ranger", "");

        assertThatThrownBy(() -> tasksService.createTask(task)).isInstanceOf(DomainException.class);
    }

    @Test
    void shouldThrowWhenTaskNameExistBefore() {
        TasksDto task1 = new TasksDto("ranger", "");

        assertThatThrownBy(() -> tasksService.createTask(task1))
                .isInstanceOf(DomainException.class);

        TasksDto task2 = new TasksDto("ranger", "");

        assertThatThrownBy(() -> tasksService.createTask(task2))
                .isInstanceOf(DomainException.class);

    }

    @Test
    void shouldDeleteTaskById() {
        when(tasksRepository.existsById("task-1")).thenReturn(true);

        Tasks oneTask = new Tasks();
        oneTask.setId("task-1");
        oneTask.setName("Première tâche");

        tasksService.deleteOneTask("task-1");

        verify(tasksRepository).deleteById("task-1");
    }

    @Test
    void shouldThrowWhenTaskDontExistBeforeDelete() {
        Tasks oneTask = new Tasks();
        oneTask.setId("task-1");
        oneTask.setName("Première tâche");

        assertThatThrownBy(() -> tasksService.deleteOneTask("task-2"))
                .isInstanceOf(DomainException.class);
    }

}