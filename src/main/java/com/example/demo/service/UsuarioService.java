package com.example.demo.service;

import com.example.demo.DTO.UsuarioDTO;
import com.example.demo.entity.Usuario;
import com.example.demo.exception.InvalidUsuarioDataException;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.validator.UsuarioValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repositorio;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repositorio,
                          PasswordEncoder passwordEncoder) {
        this.repositorio = repositorio;
        this.passwordEncoder = passwordEncoder;
    }

    private UsuarioDTO convertirDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                null
        );
    }

    public UsuarioDTO registrar(UsuarioDTO dto) {

        if (dto == null
                || !UsuarioValidator.validarNombre(dto.getNombre())
                || !UsuarioValidator.validarEmail(dto.getEmail())
                || !UsuarioValidator.validarPassword(dto.getPassword())) {

            throw new InvalidUsuarioDataException(
                    "Datos inválidos. Verifica nombre, email y contraseña (mínimo 6 caracteres)."
            );
        }

        if (repositorio.existsByEmail(dto.getEmail())) {
            throw new InvalidUsuarioDataException("El email ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        return convertirDTO(repositorio.save(usuario));
    }

    public UsuarioDTO login(UsuarioDTO dto) {

        if (dto == null
                || !UsuarioValidator.validarEmail(dto.getEmail())
                || dto.getPassword() == null) {

            throw new InvalidUsuarioDataException("Email y contraseña son obligatorios");
        }

        Usuario usuario = repositorio.findByEmail(dto.getEmail()).orElse(null);

        if (usuario == null
                || !passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
            return null;
        }

        return convertirDTO(usuario);
    }
}