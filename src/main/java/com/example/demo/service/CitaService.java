package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.DTO.CitaDTO;
import com.example.demo.entity.Cita;
import com.example.demo.exception.InvalidCitaDataException;
import com.example.demo.repository.CitaRepository;
import com.example.demo.validator.CitaValidator;
import org.springframework.stereotype.Service;

@Service
public class CitaService {

    private final CitaRepository repositorio;

    // Inyección de dependencias
    public CitaService(CitaRepository repositorio) {
        this.repositorio = repositorio;
    }

    // Convierte una entidad Cita en un DTO
    private CitaDTO convertirDTO(Cita cita) {
        return new CitaDTO(
                cita.getId(),
                cita.getCliente(),
                cita.getServicio(),
                cita.getFecha(),
                cita.getHora(),
                cita.getEstado()
        );
    }

    // Convierte un DTO en una entidad Cita
    private Cita convertirCita(CitaDTO dto) {
        return new Cita(
                null, // el ID lo genera la base de datos
                dto.getCliente(),
                dto.getServicio(),
                dto.getFecha(),
                dto.getHora(),
                dto.getEstado()
        );
    }

    // Listar todas las citas
    public List<CitaDTO> listarCitas() {
        return repositorio.findAll()
                .stream()
                .map(this::convertirDTO)
                .collect(Collectors.toList());
    }

    // Buscar una cita por ID
    public CitaDTO buscarPorId(int id) {
        return repositorio.findById(id)
                .map(this::convertirDTO)
                .orElse(null);
    }

    // Registrar una nueva cita
    public CitaDTO guardarCita(CitaDTO dto) {
        validarCita(dto);
        Cita guardada = repositorio.save(convertirCita(dto));
        return convertirDTO(guardada);
    }

    // Actualizar una cita existente
    public CitaDTO actualizarCita(int id, CitaDTO dto) {

        validarCita(dto);

        Cita citaExistente = repositorio.findById(id).orElse(null);

        if (citaExistente == null) {
            return null;
        }

        citaExistente.setCliente(dto.getCliente());
        citaExistente.setServicio(dto.getServicio());
        citaExistente.setFecha(dto.getFecha());
        citaExistente.setHora(dto.getHora());
        citaExistente.setEstado(dto.getEstado());

        return convertirDTO(repositorio.save(citaExistente));
    }

    // Eliminar una cita por ID
    public boolean eliminarCita(int id) {

        if (!repositorio.existsById(id)) {
            return false;
        }

        repositorio.deleteById(id);
        return true;
    }

    // Validar los datos antes de guardar o actualizar
    private void validarCita(CitaDTO dto) {

        if (dto == null
                || !CitaValidator.validarCliente(dto.getCliente())
                || !CitaValidator.validarServicio(dto.getServicio())
                || !CitaValidator.validarFechaHora(dto.getFecha(), dto.getHora())
                || !CitaValidator.validarEstado(dto.getEstado())) {

            throw new InvalidCitaDataException(
                    "Los datos de la cita son inválidos. Verifica cliente, servicio, fecha, hora y estado."
            );
        }
    }
}