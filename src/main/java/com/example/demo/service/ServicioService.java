package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.exception.InvalidServicioDataException;
import com.example.demo.DTO.ServicioDTO;
import com.example.demo.validator.ServicioValidator;
import com.example.demo.entity.Servicio;
import com.example.demo.repository.ServicioRepository;
import org.springframework.stereotype.Service;

@Service
public class ServicioService {

    private final ServicioRepository repositorio;

    // Constructor para conectar el servicio con el repositorio.
    public ServicioService(ServicioRepository repositorio) {
        this.repositorio = repositorio;
    }

    // Convierte una entidad Servicio en un DTO.
    private ServicioDTO convertirDTO(Servicio servicio) {
        return new ServicioDTO(
                servicio.getId(),
                servicio.getNombre(),
                servicio.getPrecio(),
                servicio.getDescripcion()
        );
    }

    // Convierte un DTO en una entidad Servicio.
    private Servicio convertirServicio(ServicioDTO dto) {
        return new Servicio(
                dto.getId(),
                dto.getNombre(),
                dto.getPrecio(),
                dto.getDescripcion()
        );
    }

    // Lista todos los servicios.
    public List<ServicioDTO> listarServicios() {
        return repositorio.findAll()
                .stream()
                .map(this::convertirDTO)
                .collect(Collectors.toList());
    }

    // Busca un servicio por su identificador.
    public ServicioDTO buscarPorId(int id) {
        return repositorio.findById(id)
                .map(this::convertirDTO)
                .orElse(null);
    }

    // Busca servicios por una parte de su nombre.
    public List<ServicioDTO> buscarPorNombre(String nombre) {
        return repositorio.findByNombreContaining(nombre)
                .stream()
                .map(this::convertirDTO)
                .collect(Collectors.toList());
    }

    // Guarda un nuevo servicio.
    public ServicioDTO guardarServicio(ServicioDTO dto) {
        validarServicio(dto);

        Servicio guardado = repositorio.save(convertirServicio(dto));

        return convertirDTO(guardado);
    }

    // Actualiza todos los datos de un servicio.
    public ServicioDTO actualizarServicio(int id, ServicioDTO dto) {
        validarServicio(dto);

        Servicio servicioExistente = repositorio.findById(id).orElse(null);

        if (servicioExistente == null) {
            return null;
        }

        servicioExistente.setNombre(dto.getNombre());
        servicioExistente.setPrecio(dto.getPrecio());
        servicioExistente.setDescripcion(dto.getDescripcion());

        Servicio actualizado = repositorio.save(servicioExistente);

        return convertirDTO(actualizado);
    }

    // Actualiza solamente los datos que se reciben.
    public ServicioDTO actualizarParcial(int id, ServicioDTO datos) {
        Servicio servicio = repositorio.findById(id).orElse(null);

        if (servicio == null) {
            return null;
        }

        if (datos.getNombre() != null) {
            if (!ServicioValidator.validarNombre(datos.getNombre())) {
                throw new InvalidServicioDataException("Nombre inválido");
            }

            servicio.setNombre(datos.getNombre());
        }

        if (datos.getPrecio() != 0) {
            if (!ServicioValidator.validarPrecio(datos.getPrecio())) {
                throw new InvalidServicioDataException("Precio inválido");
            }

            servicio.setPrecio(datos.getPrecio());
        }

        if (datos.getDescripcion() != null) {
            servicio.setDescripcion(datos.getDescripcion());
        }

        Servicio actualizado = repositorio.save(servicio);

        return convertirDTO(actualizado);
    }

    // Elimina un servicio por su identificador.
    public boolean eliminarServicio(int id) {
        if (!repositorio.existsById(id)) {
            return false;
        }

        repositorio.deleteById(id);

        return true;
    }

    // Valida los datos antes de guardar o actualizar.
    private void validarServicio(ServicioDTO dto) {
        if (dto == null ||
                !ServicioValidator.validarNombre(dto.getNombre()) ||
                !ServicioValidator.validarPrecio(dto.getPrecio())) {

            throw new InvalidServicioDataException(
                    "Los datos del servicio son inválidos"
            );
        }
    }
}