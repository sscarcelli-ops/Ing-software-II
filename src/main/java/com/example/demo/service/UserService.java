package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository UserRepository;

    public List<User> listarTodos() {
        return UserRepository.findAll();
    }

    public Optional<User> buscarPorId(Long id) {
        return UserRepository.findById(id);
    }

    public Optional<User> buscarPorEmail(String email) {
        return UserRepository.findByEmail(email);
    }

    public User guardar(User usuario) {
        return UserRepository.save(usuario);
    }

    public void eliminar(Long id) {
        UserRepository.deleteById(id);
    }
}