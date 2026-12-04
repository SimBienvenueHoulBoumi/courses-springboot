package com.simdev.clean;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.simdev.clean.entities.Task;

class EntityTest {

    @Test
    void testTaskCreation() {
        Task task = new Task("Test", "Description");
        assertNotNull(task.getId());
        assertEquals("Test", task.getName());
        assertEquals("Description", task.getDescription());
    }
}
