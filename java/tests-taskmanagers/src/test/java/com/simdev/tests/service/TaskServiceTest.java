package com.simdev.tests.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.simdev.tests.model.Task;
import com.simdev.tests.repository.TaskRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * TEST UNITAIRE : aucun contexte Spring, aucune base de données. Le repository est remplacé par un
 * mock Mockito : on teste uniquement la logique du service.
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createTaskSavesTaskWhenInputIsValid() {
        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Task created = taskService.createTask("Acheter du pain", "Boulangerie");

        assertThat(created.getName()).isEqualTo("Acheter du pain");
        assertThat(created.getDescription()).isEqualTo("Boulangerie");
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void createTaskRejectsDuplicateName() {
        when(taskRepository.findByName("Doublon"))
                .thenReturn(Optional.of(new Task("Doublon", "Déjà là")));

        assertThatThrownBy(() -> taskService.createTask("Doublon", "Nouvelle description"))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("La tâche existe déjà");

        // Vérifie qu'il n'y a eu aucune sauvegarde
        verify(taskRepository, never()).save(any());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void createTaskRejectsBlankName(String name) {
        assertThatThrownBy(() -> taskService.createTask(name, "Description"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Le nom ne peut pas être vide");

        verify(taskRepository, never()).save(any());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void createTaskRejectsBlankDescription(String description) {
        assertThatThrownBy(() -> taskService.createTask("Nom", description))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("La description ne peut pas être vide");

        verify(taskRepository, never()).save(any());
    }

    @Test
    void deleteTaskReturnsFalseWhenTaskDoesNotExist() {
        when(taskRepository.existsById("inconnu")).thenReturn(false);

        assertThat(taskService.deleteTask("inconnu")).isFalse();
        verify(taskRepository, never()).deleteById(any());
    }
}
