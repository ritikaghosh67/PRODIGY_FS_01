package com.example.auth.controller;

import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    UserRepository repo;

    @Autowired
    BCryptPasswordEncoder encoder;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String saveUser(User user){

        user.setPassword(
                encoder.encode(user.getPassword())
        );

        repo.save(user);

        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(User user, Model model){

        User dbUser =
                repo.findByUsername(user.getUsername());

        if(dbUser!=null &&
           encoder.matches(
             user.getPassword(),
             dbUser.getPassword())) {

            model.addAttribute(
                    "name",
                    dbUser.getUsername());

            return "dashboard";
        }

        model.addAttribute(
                "error",
                "Invalid Credentials");

        return "login";
    }
}