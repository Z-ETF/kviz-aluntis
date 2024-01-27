package com.aluntis.tim_luna.kviz.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/user")
    public String home(){
        return "Hello, User";
    }
    
    @GetMapping("/admin")
    public String admin(){
        return "Hello, Admin";
    }
    
    @GetMapping("/sign-in")
    public String signIn(){
        return "Please Sign in";
    }
}
