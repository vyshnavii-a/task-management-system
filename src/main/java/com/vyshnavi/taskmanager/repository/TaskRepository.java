package com.vyshnavi.taskmanager.repository;

import com.vyshnavi.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
