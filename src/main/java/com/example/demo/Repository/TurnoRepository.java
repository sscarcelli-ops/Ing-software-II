package com.example.demo.Repository;

import com.example.demo.entity.Turno;
import com.example.demo.entity.Paciente;
import com.example.demo.entity.EstadoTurno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TurnoRepository extends JpaRepository<Turno, Long> {
    List<Turno> findByPaciente(Paciente paciente);
    List<Turno> findByFecha(LocalDate fecha);
    List<Turno> findByEstado(EstadoTurno estado);

}


