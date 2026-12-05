package com.example.demo.repository;

// Importamos JpaRepository para trabajar con la base de datos mediante JPA
import com.example.demo.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

// Indicamos que este repositorio trabajará con la entidad Cita
// y que su identificador es de tipo Integer
public interface CitaRepository extends JpaRepository<Cita, Integer> {

    // JpaRepository proporciona automáticamente los siguientes métodos:
    //
    // findAll()       -> Consulta todas las citas.
    // findById(id)    -> Busca una cita por su identificador.
    // save(cita)      -> Guarda o actualiza una cita.
    // deleteById(id)  -> Elimina una cita por su identificador.
    // count()         -> Cuenta todas las citas.
    // existsById(id)  -> Comprueba si existe una cita.

}