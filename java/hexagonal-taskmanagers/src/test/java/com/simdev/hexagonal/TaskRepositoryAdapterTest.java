package com.simdev.hexagonal;

import com.simdev.hexagonal.domain.Task;
import com.simdev.hexagonal.infrastructure.TaskRepositoryAdapter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

class TaskRepositoryAdapterTest {

    @Test
    void testSaveAndFindById() {
        TaskRepositoryAdapter adapter = new TaskRepositoryAdapter();
        Task task = new Task("Test", "Description");

        Task saved = adapter.save(task);
        assertNotNull(saved.getId());
        assertEquals("Test", saved.getName());

        Optional<Task> found = adapter.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Test", found.get().getName());
    }

    @Test
    void testFindByName() {
        TaskRepositoryAdapter adapter = new TaskRepositoryAdapter();
        Task task1 = new Task("Unique", "First");
        Task task2 = new Task("Different", "Second");

        adapter.save(task1);

        Optional<Task> found = adapter.findByName("Unique");
        assertTrue(found.isPresent());
        assertEquals("Unique", found.get().getName());

        // Different name should not be found
        Optional<Task> notFound = adapter.findByName("Different");
        assertFalse(notFound.isPresent());
    }

    @Test
    void testDeleteById() {
        TaskRepositoryAdapter adapter = new TaskRepositoryAdapter();
        Task saved = adapter.save(new Task("A", "Description"));

        adapter.deleteById(saved.getId());

        assertFalse(adapter.findById(saved.getId()).isPresent());
    }

    @Test
    void testTwoTasksSavedQuicklyKeepDistinctIds() {
        TaskRepositoryAdapter adapter = new TaskRepositoryAdapter();
        Task first = adapter.save(new Task("First", "Description"));
        Task second = adapter.save(new Task("Second", "Description"));

        assertNotEquals(first.getId(), second.getId());
        assertEquals("First", adapter.findById(first.getId()).get().getName());
    }

    @Test
    void adapterImplementsRepositoryPort() {
        assertTrue(com.simdev.hexagonal.application.TaskRepository.class.isAssignableFrom(TaskRepositoryAdapter.class));
    }
}
