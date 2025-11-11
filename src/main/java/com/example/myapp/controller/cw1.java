package com.example.myapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class cw1 {

    @GetMapping("/student")
    public String studentPage() {
        return "student"; // Renders student.html
    }
}