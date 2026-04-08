package com.minku.spring_boot_app1.service;

import com.minku.spring_boot_app1.ResourceNotFoundException;
import com.minku.spring_boot_app1.model.User;
import com.minku.spring_boot_app1.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public String addUser(User user) {
        userRepo.save(user);
        return "Saved!";
    }

    public User getUserById(Integer id) {
        return userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found!"));
    }
}
