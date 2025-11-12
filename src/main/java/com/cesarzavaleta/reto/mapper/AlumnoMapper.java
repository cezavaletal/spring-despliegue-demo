package com.cesarzavaleta.reto.mapper;

import com.cesarzavaleta.reto.dto.AlumnoDto;
import com.cesarzavaleta.reto.entity.Alumno;
import com.cesarzavaleta.reto.enums.EstadoAlumno;

/**
 * The type Alumno mapper.
 */
public class AlumnoMapper {

    /**
     * To dto alumno dto.
     *
     * @param alumno the alumno
     * @return the alumno dto
     */
    public static AlumnoDto toDto(Alumno alumno) {
        return new AlumnoDto(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getApellido(),
                alumno.getEstado(),
                alumno.getEdad()
        );
    }

    /**
     * To entity alumno.
     *
     * @param dto the dto
     * @return the alumno
     */
    public static Alumno toEntity(AlumnoDto dto) {
        Alumno alumno = new Alumno();
        alumno.setId(dto.getId());
        alumno.setNombre(dto.getNombre());
        alumno.setApellido(dto.getApellido());
        if (dto.getEstado() != null) {
            alumno.setEstado(dto.getEstado());
        } else {
            alumno.setEstado(EstadoAlumno.ACTIVO.name());
        }
        alumno.setEdad(dto.getEdad());
        return alumno;
    }
}
