package com.simdev.hexagonal;

import com.simdev.hexagonal.domain.Task;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskDomainTest {

    @Test
    void testTaskCreation() {
        Task task = new Task("Acheter du pain", "Aller à la boulangerie");

        assertNotNull(task.getName());
        assertEquals("Acheter du pain", task.getName());
        assertEquals("Aller à la boulangerie", task.getDescription());

        // Test setters
        task.setName("Lire un livre");
        assertEquals("Lire un livre", task.getName());
    }

    @Test
    void testTaskEmptyNameShouldBeAllowed() {
        // In hexagonal, domain doesn't validate - that's application layer
        Task task = new Task("", "Description");
        assertTrue(task.getName().isEmpty());
    }
}
