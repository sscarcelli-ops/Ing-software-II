package com.example.demo.controller;

import com.example.demo.service.TurnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private TurnoService turnoService;

    @GetMapping("/agenda")
    public String agendaDoctor(Model model) {
        model.addAttribute("turnos", turnoService.listarTodos());
        return "/agenda";
    }
}