package com.example.demo.controller;

import java.util.List;

import com.example.demo.DTO.CitaDTO;
import com.example.demo.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas", description = "API para la gestión de citas")
public class CitaController {

    private final CitaService citaService;

    // Constructor para conectar el controlador con el servicio
    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    // Lista todas las citas
    @GetMapping
    @Operation(summary = "Listar citas")
    public ResponseEntity<List<CitaDTO>> listarCitas() {
        return ResponseEntity.ok(citaService.listarCitas());
    }

    // Busca una cita por su ID
    @GetMapping("/{id}")
    @Operation(summary = "Buscar cita por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cita encontrada"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada")
    })
    public ResponseEntity<CitaDTO> buscarPorId(
            @Parameter(description = "ID de la cita")
            @PathVariable int id) {

        CitaDTO cita = citaService.buscarPorId(id);

        if (cita == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cita);
    }

    // Registra una nueva cita
    @PostMapping
    @Operation(summary = "Registrar cita")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cita creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<CitaDTO> guardarCita(@RequestBody CitaDTO cita) {

        CitaDTO nueva = citaService.guardarCita(cita);

        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // Actualiza una cita existente
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cita")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cita actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada")
    })
    public ResponseEntity<CitaDTO> actualizarCita(
            @PathVariable int id,
            @RequestBody CitaDTO cita) {

        CitaDTO actualizada = citaService.actualizarCita(id, cita);

        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizada);
    }

    // Elimina una cita por su ID
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cita")
    public ResponseEntity<Void> eliminarCita(@PathVariable int id) {

        if (!citaService.eliminarCita(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}