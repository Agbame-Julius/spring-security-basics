package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@PreAuthorize("hasAuthority('read')")
public class UserController {

    @GetMapping("/hello")
    public String getMessage(){
        return "Welcome back";
    }

    @GetMapping("/admin")
    public String adminPage(){
        return "Welcome to admin page";
    }

    @PostMapping("/post")
    public String writeUser(){
        return "Creating user.....";
    }
}
