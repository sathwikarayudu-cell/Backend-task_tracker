package com.role.tasktracker.management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.role.tasktracker.management.entity.Task;
import com.role.tasktracker.management.entity.User;
import com.role.tasktracker.management.repository.TaskRepository;
import com.role.tasktracker.management.repository.UserRepository;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private TaskRepository taskRepo;
    
    @Autowired
    private BCryptPasswordEncoder encoder;

    public User addUser(User u) {
        u.setPassword(encoder.encode(u.getPassword())); // ✅ important
        return userRepo.save(u);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

   

    public String deleteUser(Long id) {
        userRepo.deleteById(id);
        return "Deleted";
    }

    public List<Task> getUserTasks(Long userId) {
        return taskRepo.findByUserId(userId);
    }
}