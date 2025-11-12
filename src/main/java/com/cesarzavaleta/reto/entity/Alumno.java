package com.cesarzavaleta.reto.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * The type Alumno.
 */
@Table("alumnos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Alumno {
    /**
     * The Id.
     */
    @Id
    private Long id;
    /**
     * The Nombre.
     */
    private String nombre;
    /**
     * The Apellido.
     */
    private String apellido;
    /**
     * The Estado.
     */
    private String estado;
    /**
     * The Edad.
     */
    private Integer edad;
}
