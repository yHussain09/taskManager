package com.tznlab.taskManager.repositories;

import com.tznlab.taskManager.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
