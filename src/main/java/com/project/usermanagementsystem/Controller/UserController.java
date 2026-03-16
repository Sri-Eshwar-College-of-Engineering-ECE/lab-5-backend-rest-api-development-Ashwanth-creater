package com.project.usermanagementsystem.Controller;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import com.project.usermanagementsystem.Entity.UserEntity;
import com.project.usermanagementsystem.Service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    public List<UserEntity> getAllUsers(){
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserEntity getUser(@PathVariable Long id){
        return service.getUser(id);
    }

    @PostMapping
    public UserEntity createUser(@Valid @RequestBody UserEntity user){
        return service.createUser(user);
    }

    @PutMapping("/{id}")
    public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user){
        return service.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }
}