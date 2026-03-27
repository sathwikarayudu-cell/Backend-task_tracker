package com.role.tasktracker.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.role.tasktracker.management.entity.Task;
import com.role.tasktracker.management.entity.User;
import com.role.tasktracker.management.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService service;

    @GetMapping("/users")
    public List<User> users() {
        return service.getAllUsers();
    }

    @PostMapping("/add-user")
    public User add(@RequestBody User user) {
        return service.addUser(user);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.deleteUser(id);
    }

    @GetMapping("/tasks/{userId}")
    public List<Task> tasks(@PathVariable Long userId) {
        return service.getUserTasks(userId);
    }
}