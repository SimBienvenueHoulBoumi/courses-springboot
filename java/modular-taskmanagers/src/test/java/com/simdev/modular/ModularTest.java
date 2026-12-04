package com.simdev.modular;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.simdev.modular.domain.Task;

class ModularTest {

    @Test
    void testModularTaskCreation() {
        Task task = new Task("Modular", "Test");
        assertNotNull(task.getId());
        assertEquals("Modular", task.getName());
        assertEquals("Test", task.getDescription());
    }
}
