package com.role.tasktracker.management.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.role.tasktracker.management.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);
}