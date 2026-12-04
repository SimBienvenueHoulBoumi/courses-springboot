package com.simdev.tests.controller;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simdev.tests.model.Task;
import com.simdev.tests.service.TaskService;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/**
 * TEST DE SLICE WEB : @WebMvcTest charge uniquement le contrôleur et la couche MVC. Le service est
 * remplacé par un mock ({@link MockitoBean}) : on teste HTTP, pas la logique métier.
 */
@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @Test
    void getTaskByIdReturns200WhenFound() throws Exception {
        when(taskService.getTaskById("t1")).thenReturn(Optional.of(new Task("Lire", "Un livre")));

        mockMvc.perform(get("/tasks/t1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Lire"));
    }

    @Test
    void getTaskByIdReturns404WhenMissing() throws Exception {
        when(taskService.getTaskById("absent")).thenReturn(Optional.empty());

        mockMvc.perform(get("/tasks/absent")).andExpect(status().isNotFound());
    }

    @Test
    void createTaskReturns201WithBody() throws Exception {
        when(taskService.createTask("Lire", "Un livre")).thenReturn(new Task("Lire", "Un livre"));

        mockMvc.perform(post("/tasks").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Lire\",\"description\":\"Un livre\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value("Un livre"));
    }

    @Test
    void createTaskReturns400WhenServiceRejectsInput() throws Exception {
        when(taskService.createTask(eq(""), anyString()))
                .thenThrow(new IllegalArgumentException("Le nom ne peut pas être vide"));

        mockMvc.perform(post("/tasks").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"description\":\"x\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Le nom ne peut pas être vide"));
    }

    @Test
    void deleteTaskReturns204WhenDeleted() throws Exception {
        when(taskService.deleteTask("t1")).thenReturn(true);

        mockMvc.perform(delete("/tasks/t1")).andExpect(status().isNoContent());
    }

    @Test
    void deleteTaskReturns404WhenMissing() throws Exception {
        when(taskService.deleteTask("absent")).thenReturn(false);

        mockMvc.perform(delete("/tasks/absent")).andExpect(status().isNotFound());
    }
}
