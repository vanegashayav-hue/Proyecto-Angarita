package com.example.demo.repository;

import com.example.demo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Busca un usuario por su correo
    Optional<Usuario> findByEmail(String email);

    // Revisa si ya existe un correo registrado
    boolean existsByEmail(String email);
}