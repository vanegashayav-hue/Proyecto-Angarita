package com.example.demo.validator;

public class UsuarioValidator {

    // El nombre no puede estar vacío
    public static boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    // El email debe tener formato válido
    public static boolean validarEmail(String email) {
        return email != null && email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$");
    }

    // La contraseña debe tener mínimo 6 caracteres
    public static boolean validarPassword(String password) {
        return password != null && password.length() >= 6;
    }
}