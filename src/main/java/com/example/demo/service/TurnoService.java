package com.example.demo.service;

import com.example.demo.Repository.TurnoRepository;
import com.example.demo.entity.EstadoTurno;
import com.example.demo.entity.Turno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TurnoService {

    @Autowired
    private TurnoRepository turnoRepository;

    public List<Turno> listarTodos() {
        return turnoRepository.findAll();
    }

    public Optional<Turno> buscarPorId(Long id) {
        return turnoRepository.findById(id);
    }

    public Turno guardar(Turno turno) {
        return turnoRepository.save(turno);
    }

    public void eliminar(Long id) {
        turnoRepository.deleteById(id);
    }

    public boolean estaDisponible(LocalDateTime fechaHora) {
        return turnoRepository.findAll().stream()
                .noneMatch(t -> t.getFecha().equals(fechaHora) && t.getHora().equals(fechaHora) && t.getEstado() != EstadoTurno.CANCELADO);
    }
}