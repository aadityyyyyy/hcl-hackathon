package com.hcl.backend.controller;

import com.hcl.backend.entity.User;
import com.hcl.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    // ✅ STEP 1: Inject repository
    @Autowired
    private UserRepository userRepository;

    // Existing test API
    @GetMapping("/api/user/test")
    public String userTest() {
        return "You are USER!";
    }

    // ✅ STEP 2: Fetch all users API
    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }
}
