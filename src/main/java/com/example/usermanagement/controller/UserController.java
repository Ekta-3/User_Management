package com.example.usermanagement.controller;

import com.example.usermanagement.entity.User;
import com.example.usermanagement.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User u1 = userService.createUser(user);
        return new ResponseEntity<>(u1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> findUser(){
        List<User> u2 = userService.findAllUser();
        return new ResponseEntity<>(u2,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> findUserByID(@PathVariable Long id){
        User u3 = userService.getUserById(id);
        return new ResponseEntity<>(u3,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user){
        User updatedUser = userService.updateUser(id, user);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return new ResponseEntity<>("User Deleted",HttpStatus.OK);
    }

}
