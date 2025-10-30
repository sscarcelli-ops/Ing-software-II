package com.example.demo.controller;
import com.example.demo.entity.EstadoTurno;
import com.example.demo.entity.Turno;
import com.example.demo.service.MailService;
import com.example.demo.service.TurnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/secretaria")
public class SecretariaController {

    @Autowired
    private TurnoService turnoService;

    @Autowired
    private MailService mailService;

    @GetMapping("/agenda")
    public String verAgenda(Model model) {
        model.addAttribute("turnos", turnoService.listarTodos());
        return "/agenda";
    }

    @GetMapping("/confirmar/{id}")
    public String confirmarTurno(@PathVariable Long id) {
        Turno turno = turnoService.buscarPorId(id).orElse(null);
        if (turno != null) {
            turno.setEstado(EstadoTurno.CONFIRMADO);
            turnoService.guardar(turno);

            // Enviar mail al paciente
            mailService.enviarConfirmacionTurno(
                    turno.getPaciente().getEmail(),
                    "Turno confirmado",
                    "Su turno con el Dr. Amado fue confirmado para el " + turno.getFecha()
            );
        }
        return "redirect:/secretaria/agenda";
    }
}