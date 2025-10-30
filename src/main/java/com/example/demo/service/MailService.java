package com.example.demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;




    public void enviarConfirmacionTurno(String destinatario, String nombrePaciente, String fechaHora) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(destinatario);
        message.setSubject("Confirmación de Turno Médico");
        message.setText("Hola " + nombrePaciente + ", tu turno fue confirmado para el día " + fechaHora + ".");
        mailSender.send(message);
    }

    public void enviarCancelacionTurno(String destinatario, String nombrePaciente, String fechaHora) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(destinatario);
        message.setSubject("Turno Cancelado");
        message.setText("Hola " + nombrePaciente + ", lamentamos informarte que el turno del día " + fechaHora + " ha sido cancelado.");
        mailSender.send(message);
    }
}