package com.example.demo.validator;

import java.time.LocalDate;
import java.time.LocalTime;

public class CitaValidator {

    // Validar nombre del cliente
    public static boolean validarCliente(String cliente) {
        return cliente != null && !cliente.trim().isEmpty();
    }

    // Validar servicio solicitado
    public static boolean validarServicio(String servicio) {
        return servicio != null && !servicio.trim().isEmpty();
    }

    // Validar fecha y hora de la cita
    public static boolean validarFechaHora(
            LocalDate fecha, LocalTime hora) {

        if (fecha == null || hora == null) {
            return false;
        }

        if (fecha.isBefore(LocalDate.now())) {
            return false;
        }

        if (fecha.isEqual(LocalDate.now())
                && !hora.isAfter(LocalTime.now())) {
            return false;
        }

        return true;
    }

    // Validar estado de la cita
    public static boolean validarEstado(String estado) {
        return estado != null &&
                (estado.equalsIgnoreCase("PENDIENTE")
                        || estado.equalsIgnoreCase("CONFIRMADA")
                        || estado.equalsIgnoreCase("CANCELADA"));
    }
}