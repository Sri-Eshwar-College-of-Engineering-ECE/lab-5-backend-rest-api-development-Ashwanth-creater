package com.project.usermanagementsystem.Service;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.project.usermanagementsystem.Entity.UserEntity;
import com.project.usermanagementsystem.Repository.UserRepository;
import com.project.usermanagementsystem.Exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public List<UserEntity> getAllUsers(){
        return repo.findAll();
    }

    public UserEntity getUser(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public UserEntity createUser(UserEntity user){
        return repo.save(user);
    }

    public UserEntity updateUser(Long id, UserEntity newUser){
        UserEntity user = getUser(id);

        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        user.setRole(newUser.getRole());

        return repo.save(user);
    }

    public void deleteUser(Long id){
        repo.deleteById(id);
    }
}