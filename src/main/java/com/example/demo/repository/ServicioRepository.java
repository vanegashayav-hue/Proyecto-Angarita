package com.example.demo.repository;

import com.example.demo.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Repositorio encargado de acceder a los servicios de la base de datos.
public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

    // Busca los servicios cuyo nombre contenga el texto indicado.
    List<Servicio> findByNombreContaining(String nombre);

}