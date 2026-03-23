package com.example.bai6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/products";
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }
}
