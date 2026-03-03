package com.faisalkhan.demowebsite.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class Home {

    @GetMapping("/")
    public String home(){
        return "welcom to my website";
    }

    @GetMapping("/name")
    public String name(){
        return "my name is khan";
    }
}
