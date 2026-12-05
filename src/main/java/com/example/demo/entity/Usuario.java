package com.example.demo.entity;

import jakarta.persistence.*;

// Entidad que representa a los usuarios del sistema
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    // El correo no se puede repetir
    @Column(unique = true, nullable = false)
    private String email;

    // Aquí se guarda la contraseña ENCRIPTADA
    @Column(nullable = false)
    private String password;

    public Usuario() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
