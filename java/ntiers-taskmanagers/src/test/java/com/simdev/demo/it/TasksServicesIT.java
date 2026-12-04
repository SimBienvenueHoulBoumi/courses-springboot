package com.simdev.demo.it;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;

import com.simdev.demo.exceptions.DomainException;
import com.simdev.demo.record.TasksDto;
import com.simdev.demo.repository.TasksRepository;
import com.simdev.demo.services.TasksServices;

@SpringBootTest
class TasksServicesIT {

    @Autowired
    private TasksRepository tasksRepository;

    private TasksServices newTasksService() {
        return new TasksServices(tasksRepository);
    }

    @Test
    void shouldCreateAndRetrieveTask() {
        TasksServices service = newTasksService();

        TasksDto dto = new TasksDto("acheter du pain", "aller a la boulangerie");
        com.simdev.demo.models.Tasks created = service.createTask(dto);

        assertThat(created.getId()).isNotNull();
        assertThat(created.getName()).isEqualTo("acheter du pain");
        assertThat(created.getDescription()).isEqualTo("aller a la boulangerie");

        assertThat(tasksRepository.findById(created.getId())).isPresent();
        assertThat(tasksRepository.findByName("acheter du pain")).isPresent();
    }

    @Test
    void shouldThrowWhenTaskNameIsBlank() {
        TasksServices service = newTasksService();

        assertThatThrownBy(() -> service.createTask(new TasksDto("", "une description")))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void shouldThrowWhenTaskDescriptionIsBlank() {
        TasksServices service = newTasksService();

        assertThatThrownBy(() -> service.createTask(new TasksDto("tache", "")))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void shouldThrowWhenTaskNameAlreadyExists() {
        TasksServices service = newTasksService();

        service.createTask(new TasksDto("tache unique", "description"));

        assertThatThrownBy(
                () -> service.createTask(new TasksDto("tache unique", "autre description")))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void shouldDeleteExistingTask() {
        TasksServices service = newTasksService();

        com.simdev.demo.models.Tasks created = service
                .createTask(new TasksDto("a supprimer", "desc"));

        service.deleteOneTask(created.getId());

        assertThat(tasksRepository.findById(created.getId())).isEmpty();
    }

    @Test
    void shouldThrowWhenDeletingNonExistingTask() {
        TasksServices service = newTasksService();

        assertThatThrownBy(() -> service.deleteOneTask("id-inexistant"))
                .isInstanceOf(DomainException.class).hasMessageContaining("Task does not exist");
    }

    @Test
    void statusShouldBeNotFoundForMissingTask() {
        TasksServices service = newTasksService();

        assertThatThrownBy(() -> service.deleteOneTask("id-inexistant")).satisfies(ex -> {
            assertThat(ex).isInstanceOf(DomainException.class);
            assertThat(((DomainException) ex).getStatus()).isEqualTo(HttpStatus.NOT_FOUND);
        });
    }
}
