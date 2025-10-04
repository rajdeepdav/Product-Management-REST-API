package com.telusko.simpleWebApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {

    @GetMapping("/")
    public String greet(){
        return "WELCOME TO RAJDEEP WORLD!!!!!!!";
    }

    @GetMapping("/about")
    public String info(){
        return "We don't teach we educate!!";
    }
}
