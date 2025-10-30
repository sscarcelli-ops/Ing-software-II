package com.example.demo.controller;
import com.example.demo.entity.EstadoTurno;
import com.example.demo.entity.Paciente;
import com.example.demo.entity.Turno;
import com.example.demo.service.MailService;
import com.example.demo.service.PacienteService;
import com.example.demo.service.TurnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/turnos")
public class TurnoController {

    @Autowired
    private TurnoService turnoService;

    @Autowired
    private MailService mailService;

    @Autowired
    private PacienteService pacienteService;


    @GetMapping("/nuevo")
    public String formularioTurno(Model model) {
        Turno turno = new Turno();
        turno.setPaciente(new Paciente()); // ← Esto es clave
        model.addAttribute("turno", turno);
        return "/nuevo";
    }


    @PostMapping("/guardar")
    public String guardarTurno(@ModelAttribute Turno turno) {
        // Guardar primero el paciente
        pacienteService.guardar(turno.getPaciente());

        // Confirmar el turno
        turno.setEstado(EstadoTurno.CONFIRMADO);
        turnoService.guardar(turno);



        // Enviar mail al paciente
        mailService.enviarConfirmacionTurno(
                turno.getPaciente().getEmail(),
                "Solicitud de turno recibida",
                "Hola " + turno.getPaciente().getNombre() + ", su turno fue solicitado para el día " + turno.getFecha()
        );

        return "redirect:/turnos/lista";
    }

    @GetMapping("/lista")
    public String listarTurnos(Model model) {
        model.addAttribute("turnos", turnoService.listarTodos());
        return "/lista";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTurno(@PathVariable Long id) {
        turnoService.eliminar(id);
        return "redirect:/turnos/lista";
    }}