package com.aluntis.tim_luna.kviz.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ErrorController {
    
    @GetMapping("/access-denied")
    public String accessDenied(){
        return "Access is Denied! Please login.";
    }
}
