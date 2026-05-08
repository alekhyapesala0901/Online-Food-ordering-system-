package com.example.springbootcreate.controller;

import com.example.springbootcreate.entity.User;
import com.example.springbootcreate.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password){

        return userService.login(email, password);
    }
}
