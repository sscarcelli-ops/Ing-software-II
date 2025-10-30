package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    private LocalTime hora;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    private String motivo;

    @Enumerated(EnumType.STRING)
    private EstadoTurno estado; // PENDIENTE / CONFIRMADO / CANCELADO
}






