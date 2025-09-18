package com.tznlab.taskManager.services;

import com.tznlab.taskManager.entities.Task;
import com.tznlab.taskManager.exceptions.TaskNotFoundException;
import com.tznlab.taskManager.repositories.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task getTaskById(Long id) {
        return this.taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found, id: " + id));
    }

    public List<Task> getAllTasks() {
        return this.taskRepository.findAll();
    }

    public Task createTask(Task task) {
        return this.taskRepository.save(task);
    }

    public Task updateTask(long id, Task updatedTaskData) {
        Task existingTask = getTaskById(id);
        existingTask.setTitle(updatedTaskData.getTitle());
        existingTask.setStatus(updatedTaskData.getStatus());
        return this.taskRepository.save(existingTask);
    }

    public Task updateTaskStatus(long id, String inProgress) {
        Task taskToUpdate = getTaskById(id);
        taskToUpdate.setStatus(inProgress);
        return this.taskRepository.save(taskToUpdate);
    }

    public void deleteTask(long id) {
        Task taskToDelete = getTaskById(id);
        this.taskRepository.delete(taskToDelete);
    }


}
