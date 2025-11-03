package com.example.demo.SERVICE;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.*;
import com.example.demo.REPOSITORY.*;
@Service


public class UserService {
    private final UserReposirory userReposirory;

    public UserService(UserReposirory userReposirory) {
        this.userReposirory = userReposirory;
    }
    public User getUserById(Long id) {
        return userReposirory.findById(id).orElse(null);
    }

    public List<User> getAllUsers() {
        return userReposirory.findAll();
    }
    public User createUser(User user) {
        return userReposirory.save(user);
    }
    public void deleteUser(Long id) {
        userReposirory.deleteById(id);
    }
    public User updateUser(Long id, User user) {
          User userexisting = userReposirory.findById(id).orElse(null);
        userexisting.setNom(user.getNom());
        userexisting.setPrenom(user.getPrenom());
        userexisting.setEmail(user.getEmail());
        userexisting.setPassword(user.getPassword());
        return userReposirory.save(userexisting);
       
    }
    
}
