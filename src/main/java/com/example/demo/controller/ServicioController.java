package com.example.demo.controller;

import java.util.List;

import com.example.demo.DTO.ServicioDTO;
import com.example.demo.service.ServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/servicios")
@Tag(name = "Servicios", description = "API para la gestión de servicios")
public class ServicioController {

    private final ServicioService servicioService;

    // Constructor para conectar el controlador con el servicio.
    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    // Lista todos los servicios registrados.
    @GetMapping
    @Operation(summary = "Listar servicios")
    public ResponseEntity<List<ServicioDTO>> listarServicios() {
        return ResponseEntity.ok(servicioService.listarServicios());
    }

    // Busca un servicio por su ID.
    @GetMapping("/{id}")
    @Operation(summary = "Buscar servicio por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Servicio encontrado"),
            @ApiResponse(responseCode = "404", description = "Servicio no encontrado")
    })
    public ResponseEntity<ServicioDTO> buscarPorId(
            @Parameter(description = "ID del servicio")
            @PathVariable int id) {

        ServicioDTO servicio = servicioService.buscarPorId(id);

        if (servicio == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(servicio);
    }

    // Busca servicios por nombre.
    @GetMapping("/buscar")
    @Operation(summary = "Buscar servicios por nombre")
    public ResponseEntity<List<ServicioDTO>> buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(servicioService.buscarPorNombre(nombre));
    }

    // Registra un nuevo servicio.
    @PostMapping
    @Operation(summary = "Registrar servicio")
    public ResponseEntity<ServicioDTO> guardarServicio(
            @RequestBody ServicioDTO servicio) {

        ServicioDTO guardado = servicioService.guardarServicio(servicio);

        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // Actualiza todos los datos de un servicio.
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar servicio")
    public ResponseEntity<ServicioDTO> actualizarServicio(
            @PathVariable int id,
            @RequestBody ServicioDTO servicio) {

        ServicioDTO actualizado = servicioService.actualizarServicio(id, servicio);

        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizado);
    }

    // Actualiza solamente los datos enviados.
    @PatchMapping("/{id}")
    @Operation(summary = "Actualizar parcialmente un servicio")
    public ResponseEntity<ServicioDTO> actualizarParcial(
            @PathVariable int id,
            @RequestBody ServicioDTO servicio) {

        ServicioDTO actualizado = servicioService.actualizarParcial(id, servicio);

        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(actualizado);
    }

    // Elimina un servicio por su ID.
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar servicio")
    public ResponseEntity<Void> eliminarServicio(@PathVariable int id) {

        boolean eliminado = servicioService.eliminarServicio(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}