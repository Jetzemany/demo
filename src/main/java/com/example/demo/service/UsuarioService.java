package com.example.demo.service;

import com.example.demo.model.Usuario;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class UsuarioService {
    // Simulamos una base de datos con una lista
    private List<Usuario> usuarios = Arrays.asList(
            new Usuario(1, "Jetzemany", "jetzemany@correo.com"),
            new Usuario(2, "Diego", "diego@correo.com"),
            new Usuario(3, "Erick", "erick@correo.com")
    );

    public List<Usuario> obtenerTodos() {
        return usuarios;
    }

    public Usuario obtenerPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}