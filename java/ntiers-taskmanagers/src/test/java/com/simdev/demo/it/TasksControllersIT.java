package com.simdev.demo.it;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.simdev.demo.controllers.TasksControllers;
import com.simdev.demo.models.Tasks;
import com.simdev.demo.record.TasksDto;
import com.simdev.demo.services.TasksServices;

class TasksControllersIT {

    @Mock
    private TasksServices tasksServices;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = standaloneSetup(new TasksControllers(tasksServices)).build();
    }

    @Test
    void getAllTasksShouldReturnEmptyList() throws Exception {
        when(tasksServices.getAllTasks()).thenReturn(List.of());

        MvcResult result = mockMvc.perform(get("/tasks/")).andExpect(status().isOk()).andReturn();

        assertThat(result.getResponse().getContentAsString()).isEqualTo("[]");
    }

    @Test
    void createTaskShouldReturnCreated() throws Exception {
        Tasks created = new Tasks();
        created.setId("task-1");
        created.setName("Tache IT");
        created.setDescription("Description IT");

        when(tasksServices.createTask(any(TasksDto.class))).thenReturn(created);

        String json = "{\"name\":\"Tache IT\",\"description\":\"Description IT\"}";

        mockMvc.perform(post("/tasks/").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated());
    }

    @Test
    void getTaskByIdShouldReturnTask() throws Exception {
        Tasks task = new Tasks();
        task.setId("task-1");
        task.setName("Tache a lire");

        when(tasksServices.getTaskById("task-1")).thenReturn(Optional.of(task));

        mockMvc.perform(get("/tasks/{id}", "task-1")).andExpect(status().isOk());
    }

    @Test
    void getTaskByIdShouldReturnNotFoundWhenMissing() throws Exception {
        when(tasksServices.getTaskById(anyString())).thenReturn(Optional.empty());

        mockMvc.perform(get("/tasks/{id}", "inconnu")).andExpect(status().isNotFound());
    }

    @Test
    void deleteTaskShouldReturnNoContent() throws Exception {
        doNothing().when(tasksServices).deleteOneTask(anyString());

        mockMvc.perform(delete("/tasks/{id}", "task-1")).andExpect(status().isNoContent());
    }
}
