package com.simdev.exceptions.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simdev.exceptions.handler.GlobalExceptionHandler;
import com.simdev.exceptions.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * TEST DE SLICE WEB : vérifie les réponses HTTP d'erreur de bout en bout. Le vrai service et le
 * vrai gestionnaire sont importés : on teste leur collaboration.
 */
@WebMvcTest(TaskController.class)
@Import({TaskService.class, GlobalExceptionHandler.class})
class TaskControllerTest {

    private static final String PROBLEM_JSON = "application/problem+json";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createTaskReturns201WhenValid() throws Exception {
        mockMvc.perform(post("/tasks").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Lire\",\"description\":\"Un livre\"}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Lire"));
    }

    @Test
    void createTaskReturns400WithFieldErrorsWhenBlank() throws Exception {
        mockMvc.perform(post("/tasks").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"description\":\"x\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(PROBLEM_JSON))
                .andExpect(jsonPath("$.errors.name").value("Le nom est obligatoire"));
    }

    @Test
    void createTaskReturns400WhenJsonIsMalformed() throws Exception {
        mockMvc.perform(
                post("/tasks").contentType(MediaType.APPLICATION_JSON).content("{\"name\":"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Corps illisible"));
    }

    @Test
    void createTaskReturns409WhenNameIsDuplicate() throws Exception {
        String body = "{\"name\":\"Doublon HTTP\",\"description\":\"x\"}";
        mockMvc.perform(post("/tasks").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/tasks").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isConflict())
                .andExpect(content().contentTypeCompatibleWith(PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void getUnknownTaskReturns404AsProblemDetail() throws Exception {
        mockMvc.perform(get("/tasks/inconnu")).andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(PROBLEM_JSON))
                .andExpect(jsonPath("$.title").value("Tâche introuvable"));
    }

    @Test
    void deleteUnknownTaskReturns404() throws Exception {
        mockMvc.perform(delete("/tasks/inconnu")).andExpect(status().isNotFound());
    }
}
