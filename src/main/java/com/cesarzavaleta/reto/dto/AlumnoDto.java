package com.cesarzavaleta.reto.dto;

import com.cesarzavaleta.reto.enums.EstadoAlumno;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * The type Alumno dto.
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AlumnoDto {


    /**
     * The Id.
     */
    private Long id;

    /**
     * The Nombre.
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    /**
     * The Apellido.
     */
    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    /**
     * The Estado.
     */
    @Pattern(regexp = EstadoAlumno.VALIDATION_REGEX,
            message = "El estado no es válido. Valores permitidos: ACTIVO, INACTIVO")
    private String estado;

    /**
     * The Edad.
     */
    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "Edad mínima 0")
    @Max(value = 150, message = "Edad máxima 150")
    private Integer edad;
}