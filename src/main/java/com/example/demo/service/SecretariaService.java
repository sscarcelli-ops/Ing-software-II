package com.example.demo.service;
import com.example.demo.Repository.SecretariaRepository;
import com.example.demo.entity.Secretaria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SecretariaService {

    @Autowired
    private SecretariaRepository secretariaRepository;

    public List<Secretaria> listarTodas() {
        return secretariaRepository.findAll();
    }

    public Optional<Secretaria> buscarPorId(Long id) {
        return secretariaRepository.findById(id);
    }

    public Secretaria guardar(Secretaria secretaria) {
        return secretariaRepository.save(secretaria);
    }

    public void eliminar(Long id) {
        secretariaRepository.deleteById(id);
    }
}
