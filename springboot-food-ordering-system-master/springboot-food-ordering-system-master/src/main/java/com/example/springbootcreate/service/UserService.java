package com.example.springbootcreate.service;

import com.example.springbootcreate.entity.User;
import com.example.springbootcreate.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // register
    public User register(User user){
        return userRepository.save(user);
    }

    // login
    public String login(String email, String password){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(user.getPassword().equals(password)){
            return "Login Success";
        }else{
            return "Invalid Password";
        }
    }

}
