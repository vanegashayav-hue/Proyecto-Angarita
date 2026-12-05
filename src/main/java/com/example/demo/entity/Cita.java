package com.example.demo.entity;

// Importamos las herramientas de JPA
import jakarta.persistence.*;

// Importamos las clases para manejar fechas y horas
import java.time.LocalDate;
import java.time.LocalTime;

// Indicamos que esta clase será una entidad de la base de datos
@Entity

// Definimos el nombre de la tabla en MySQL
@Table(name = "citas")
public class Cita {

    // Identificador único de cada cita
    @Id

    // Genera automáticamente el ID en la base de datos
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre del cliente que solicita la cita
    private String cliente;

    // Nombre del servicio que desea realizarse
    private String servicio;

    // Fecha en la que se realizará la cita
    private LocalDate fecha;

    // Hora programada para la cita
    private LocalTime hora;

    // Estado actual de la cita
    private String estado;

    // Constructor vacío necesario para JPA
    public Cita() {
    }

    // Constructor para inicializar todos los atributos
    public Cita(Integer id, String cliente, String servicio,
                LocalDate fecha, LocalTime hora, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.servicio = servicio;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
    }

    // Obtiene el ID de la cita
    public Integer getId() {
        return id;
    }

    // Modifica el ID de la cita
    public void setId(Integer id) {
        this.id = id;
    }

    // Obtiene el nombre del cliente
    public String getCliente() {
        return cliente;
    }

    // Modifica el nombre del cliente
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    // Obtiene el servicio solicitado
    public String getServicio() {
        return servicio;
    }

    // Modifica el servicio solicitado
    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    // Obtiene la fecha de la cita
    public LocalDate getFecha() {
        return fecha;
    }

    // Modifica la fecha de la cita
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    // Obtiene la hora de la cita
    public LocalTime getHora() {
        return hora;
    }

    // Modifica la hora de la cita
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    // Obtiene el estado de la cita
    public String getEstado() {
        return estado;
    }

    // Modifica el estado de la cita
    public void setEstado(String estado) {
        this.estado = estado;
    }
}