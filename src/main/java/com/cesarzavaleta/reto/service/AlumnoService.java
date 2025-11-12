package com.cesarzavaleta.reto.service;

import com.cesarzavaleta.reto.dto.AlumnoDto;
import com.cesarzavaleta.reto.entity.Alumno;
import com.cesarzavaleta.reto.enums.EstadoAlumno;
import com.cesarzavaleta.reto.mapper.AlumnoMapper;
import com.cesarzavaleta.reto.repository.AlumnoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * The type Alumno service.
 */
@Service
public class AlumnoService {

    /**
     * The Alumno repository.
     */
    private final AlumnoRepository alumnoRepository;

    /**
     * Instantiates a new Alumno service.
     *
     * @param alumnoRepository the alumno repository
     */
    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    /**
     * Gets alumno repository.
     *
     * @return the alumno repository
     */
    public AlumnoRepository getAlumnoRepository() {
        return alumnoRepository;
    }


    /**
     * Find all flux.
     *
     * @return the flux
     */
    public Flux<AlumnoDto> findAll() {
        return this.alumnoRepository
                .findAllByEstado(EstadoAlumno.ACTIVO.name())
                .map(AlumnoMapper::toDto);
    }

    /**
     * Save alumno mono.
     *
     * @param alumnoDtoMono the alumno dto mono
     * @return the mono
     */
    public Mono<AlumnoDto> saveAlumno(Mono<AlumnoDto> alumnoDtoMono) {
        return alumnoDtoMono.flatMap(dto -> {
            if (dto.getId() != null) {
                return this.alumnoRepository.findById(dto.getId())
                        .flatMap(existingAlumno -> Mono.error(new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "El alumno con id " + dto.getId() + " ya existe."
                        )))
                        .switchIfEmpty(Mono.defer(() -> {
                            Alumno newAlumno = AlumnoMapper.toEntity(dto);
                            newAlumno.setId(null);
                            return this.alumnoRepository.save(newAlumno);
                        }))
                        .map(saved -> AlumnoMapper.toDto((Alumno) saved));
            } else {
                Alumno newAlumno = AlumnoMapper.toEntity(dto);
                return this.alumnoRepository.save(newAlumno).map(AlumnoMapper::toDto);
            }


        });
    }

}
