package com.minku.spring_boot_app1.controller;

import com.minku.spring_boot_app1.model.User;
import com.minku.spring_boot_app1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("{id}")
    public User getUserById(@PathVariable Integer id){
        return userService.getUserById(id);
    }

    @PostMapping
    public String addUser(@RequestBody User user){
        return userService.addUser(user);
    }
}
