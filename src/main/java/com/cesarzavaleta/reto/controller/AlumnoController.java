package com.cesarzavaleta.reto.controller;


import com.cesarzavaleta.reto.dto.AlumnoDto;
import com.cesarzavaleta.reto.service.AlumnoService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * The type Alumno controller.
 */
@RestController
@RequestMapping("alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;

    private final Validator validator;

    /**
     * Instantiates a new Alumno controller.
     *
     * @param alumnoService the alumno service
     * @param validator     the validator
     */
    public AlumnoController(AlumnoService alumnoService, jakarta.validation.Validator validator) {
        this.alumnoService = alumnoService;
        this.validator = validator;
    }

    /**
     * Find all flux.
     *
     * @return the flux
     */
    @GetMapping
    public Flux<AlumnoDto> findAll() {
        return alumnoService.findAll();
    }

    /**
     * Save mono.
     *
     * @param alumnoDto the alumno dto
     * @return the mono
     */
    @PostMapping
    public Mono<ResponseEntity<?>> save(@RequestBody Mono<AlumnoDto> alumnoDto) {
        return alumnoDto.flatMap(dto -> {
            Set<ConstraintViolation<AlumnoDto>> violations = validator.validate(dto);
            if (!violations.isEmpty()) {
                return Mono.error(new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        violations.stream().map(ConstraintViolation::getMessage)
                                .collect(Collectors.joining(", "))
                ));
            }
            return alumnoService.saveAlumno(Mono.just(dto))
                    .map(ResponseEntity::ok);
        });
    }


}
