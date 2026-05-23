package com.saldanha.book_manager.controller;

import com.saldanha.book_manager.entity.User;
import com.saldanha.book_manager.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RequestMapping("bookmanager/user")
@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){this.userService = userService;}

    @GetMapping()
    public ResponseEntity<List<User>> getUser(){
        List<User> result = userService.listUsers();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable UUID userId){
        User result = userService.getUserById(userId);
        return ResponseEntity.ok(result);
    }

    @PostMapping()
    public ResponseEntity<?> createUser(@RequestBody User user){
        userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);

    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> putUser(@RequestBody User user){
        userService.putUser(user);
        return ResponseEntity.ok(user);
    }


    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable UUID userId){
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }



}
