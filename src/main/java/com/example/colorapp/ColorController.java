package com.example.colorapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ColorController {

    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    @PostMapping("/submit")
    public String showColor(@RequestParam String color, Model model) {
        model.addAttribute("color", color);
        return "result";
    }
}