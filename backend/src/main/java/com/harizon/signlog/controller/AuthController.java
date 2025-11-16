package com.harizon.signlog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harizon.signlog.model.User;
import com.harizon.signlog.repository.UserRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        repo.save(user);
        return "Signup Successful!";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByEmail(user.getEmail());

        if (dbUser == null) {
            return "User Not Found!";
        }

        if (!dbUser.getPassword().equals(user.getPassword())) {
            return "Invalid Password!";
        }

        return "Login Successful!";
    }
}
