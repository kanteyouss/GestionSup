package com.monprojet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String home() {
        return "redirect:/api/categories/all";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Admin page - Accès autorisé";
    }

    @GetMapping("/user")
    public String user() {
        return "User page - Accès autorisé";
    }
}
