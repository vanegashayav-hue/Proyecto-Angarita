
package com.example.demo.entity;

// Importamos las herramientas de JPA
import jakarta.persistence.*;

// Indicamos que esta clase representa una entidad de la base de datos
@Entity

// Indicamos el nombre de la tabla en MySQL
@Table(name = "servicios")
public class Servicio {

    // Identificador único del servicio
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre del servicio de belleza
    private String nombre;

    // Precio del servicio
    private double precio;

    // Descripción del servicio
    private String descripcion;

    // Constructor vacío necesario para JPA
    public Servicio() {
    }

    // Constructor con todos los atributos
    public Servicio(Integer id, String nombre, double precio, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    // Obtiene el ID
    public Integer getId() {
        return id;
    }

    // Modifica el ID
    public void setId(Integer id) {
        this.id = id;
    }

    // Obtiene el nombre
    public String getNombre() {
        return nombre;
    }

    // Modifica el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Obtiene el precio
    public double getPrecio() {
        return precio;
    }

    // Modifica el precio
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Obtiene la descripción
    public String getDescripcion() {
        return descripcion;
    }

    // Modifica la descripción
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
