package com.example.demo.controller;

import java.util.Map;

import com.example.demo.DTO.UsuarioDTO;
import com.example.demo.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "Usuarios", description = "Registro y login de usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Constructor para conectar el controlador con el servicio
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // POST /auth/registro: crea un usuario nuevo
    @PostMapping("/registro")
    @Operation(summary = "Registrar usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario registrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o email repetido")
    })
    public ResponseEntity<UsuarioDTO> registro(@RequestBody UsuarioDTO usuario) {

        UsuarioDTO nuevo = usuarioService.registrar(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // POST /auth/login: valida email y contraseña
    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login exitoso"),
            @ApiResponse(responseCode = "401", description = "Credenciales incorrectas")
    })
    public ResponseEntity<?> login(@RequestBody UsuarioDTO usuario) {

        UsuarioDTO autenticado = usuarioService.login(usuario);

        if (autenticado == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Credenciales incorrectas"));
        }

        return ResponseEntity.ok(autenticado);
    }
}