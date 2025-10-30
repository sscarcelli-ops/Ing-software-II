package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // Página principal
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // Vista de login
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro"; // Registro de pacientes
    }
}