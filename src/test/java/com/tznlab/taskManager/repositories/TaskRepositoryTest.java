package com.tznlab.taskManager.repositories;

import com.tznlab.taskManager.entities.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class TaskRepositoryTest {

    @Autowired
    TaskRepository taskRepository;

    @Test
    void testSaveTask() {
        // arrange
        Task task = new Task("Test Task", "To do");

        // act
        Task savedTask = taskRepository.save(task);

        // assert
        assertNotNull(savedTask);
        assertEquals("Test Task", savedTask.getTitle());
    }

    @Test
    void testUpdateTask() {
        // arrange
        Task task = new Task("Test Task", "To do");
        taskRepository.save(task);

        // act
        task.setStatus("Done");
        taskRepository.save(task);
        Optional<Task> optionalTask = taskRepository.findById(task.getId());

        // assert
        assertFalse(optionalTask.isEmpty());
        assertEquals("Done", optionalTask.get().getStatus());
    }

    @Test
    void testDeleteTask() {
        // arrange
        Task task = new Task("Task to delete", "Done");
        taskRepository.save(task);

        // act
        taskRepository.delete(task);
        Optional<Task> deletedTask = taskRepository.findById(task.getId());

        // assert
        assertFalse(deletedTask.isPresent());
    }

    @Test
    void testFindAllTasks() {
// arrange
        Task task1 = new Task("Task 1", "Done");
        taskRepository.save(task1);
        Task task2 = new Task("Task 2", "To do");
        taskRepository.save(task2);

        // act
        List<Task> tasks = taskRepository.findAll();

        // assert
        assertEquals(2, tasks.size());
    }

    @Test
    void testFindTaskById() {
        // arrange
        Task task = new Task("Test Task", "To do");
        taskRepository.save(task);

        // act
        Optional<Task> taskOptional = taskRepository.findById(task.getId());

        // assert
        assertFalse(taskOptional.isEmpty());
        assertEquals(task.getId(), taskOptional.get().getId());
    }
}
