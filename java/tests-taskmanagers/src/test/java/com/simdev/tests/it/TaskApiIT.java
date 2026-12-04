package com.simdev.tests.it;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * TEST D'INTÉGRATION : démarre tout le contexte Spring et la base H2. Parcourt le scénario complet
 * : création, lecture, suppression.
 */
@SpringBootTest
@AutoConfigureMockMvc
class TaskApiIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createReadThenDeleteTask() throws Exception {
        String location = mockMvc
                .perform(post("/tasks").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Scénario IT\",\"description\":\"Bout en bout\"}"))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

        String id = location.replaceAll(".*\"id\":\"([^\"]+)\".*", "$1");

        mockMvc.perform(get("/tasks/" + id)).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Scénario IT"));

        mockMvc.perform(delete("/tasks/" + id)).andExpect(status().isNoContent());

        mockMvc.perform(get("/tasks/" + id)).andExpect(status().isNotFound());
    }
}
