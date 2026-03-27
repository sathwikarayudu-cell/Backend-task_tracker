package com.role.tasktracker.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.role.tasktracker.management.dto.LoginRequest;
import com.role.tasktracker.management.dto.SignupRequest;
import com.role.tasktracker.management.entity.User;
import com.role.tasktracker.management.repository.UserRepository;
import com.role.tasktracker.management.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JwtUtil jwt;

    public User signup(SignupRequest req) {
        User u = new User();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setRole(req.getRole());
        return repo.save(u);
    }

    public String login(LoginRequest req) {
        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwt.generateToken(user.getEmail(), user.getRole());
    }
}