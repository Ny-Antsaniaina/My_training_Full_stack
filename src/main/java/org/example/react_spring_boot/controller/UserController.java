package org.example.react_spring_boot.controller;

import org.example.react_spring_boot.Entity.User;
import org.example.react_spring_boot.Repository.UserRepository;
import org.example.react_spring_boot.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/insert")
    public ResponseEntity<User> getUser(@RequestBody User user) {
        User add = userService.addUser(user);
        return ResponseEntity.ok(add);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }

}
