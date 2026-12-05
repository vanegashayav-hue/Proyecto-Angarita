package com.example.demo.DTO;

// DTO encargado de transportar los datos de un servicio.
public class ServicioDTO {

    // Atributos del servicio.
    private int id;
    private String nombre;
    private double precio;
    private String descripcion;

    // Constructor vacío.
    public ServicioDTO() {
    }

    // Constructor con todos los atributos.
    public ServicioDTO(int id, String nombre, double precio, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    // Obtiene el ID.
    public int getId() {
        return id;
    }

    // Modifica el ID.
    public void setId(int id) {
        this.id = id;
    }

    // Obtiene el nombre.
    public String getNombre() {
        return nombre;
    }

    // Modifica el nombre.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Obtiene el precio.
    public double getPrecio() {
        return precio;
    }

    // Modifica el precio.
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Obtiene la descripción.
    public String getDescripcion() {
        return descripcion;
    }

    // Modifica la descripción.
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}