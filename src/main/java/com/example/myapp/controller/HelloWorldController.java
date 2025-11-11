package com.example.myapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
@Controller
public class HelloWorldController {

    @GetMapping("/helloworld")
    public String hello222() {
        return "HelloWorld";
    }
}