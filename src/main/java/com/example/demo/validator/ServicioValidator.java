package com.example.demo.validator;

public class ServicioValidator {

    public static boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    public static boolean validarPrecio(double precio) {
        return precio > 0;
    }

    public static boolean validarDescripcion(String descripcion) {
        return descripcion != null && !descripcion.trim().isEmpty();
    }
}
