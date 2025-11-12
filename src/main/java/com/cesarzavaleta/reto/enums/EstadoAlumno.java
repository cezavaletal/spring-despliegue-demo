package com.cesarzavaleta.reto.enums;

/**
 * The enum Estado alumno.
 */
public enum EstadoAlumno {
    /**
     * Activo estado alumno.
     */
    ACTIVO,
    /**
     * Inactivo estado alumno.
     */
    INACTIVO;

    /**
     * The constant VALIDATION_REGEX.
     */
    public static final String VALIDATION_REGEX = "ACTIVO|INACTIVO";
}