package com.role.tasktracker.management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.role.tasktracker.management.entity.Task;
import com.role.tasktracker.management.entity.User;
import com.role.tasktracker.management.repository.TaskRepository;
import com.role.tasktracker.management.repository.UserRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    @Autowired
    private UserRepository userRepo;

    public Task create(Task task, String email) {
        User user = userRepo.findByEmail(email).get();
        task.setUser(user);
        return repo.save(task);
    }

    public List<Task> getTasks(String email) {
        User user = userRepo.findByEmail(email).get();
        return repo.findByUserId(user.getId());
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Task update(Long id, Task t) {
        Task task = repo.findById(id).get();
        task.setTitle(t.getTitle());
        task.setDescription(t.getDescription());
        task.setPriority(t.getPriority());
        task.setStatus(t.getStatus());
        task.setDueDate(t.getDueDate());
        return repo.save(task);
    }
}