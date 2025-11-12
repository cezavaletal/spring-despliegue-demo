package com.cesarzavaleta.reto.service;

import com.cesarzavaleta.reto.dto.AlumnoDto;
import com.cesarzavaleta.reto.entity.Alumno;
import com.cesarzavaleta.reto.enums.EstadoAlumno;
import com.cesarzavaleta.reto.repository.AlumnoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;


@AutoConfigureWebTestClient
@SpringBootTest
class AlumnoServiceTest {


    @Mock
    private AlumnoRepository alumnoRepository;

    @InjectMocks
    private AlumnoService alumnoService;

    private Alumno alumnoActivo;
    private Alumno alumnoInactivo;


    @BeforeEach
    void setUp() {
        alumnoActivo = new Alumno(1L, "Juan", "Perez", EstadoAlumno.ACTIVO.name(), 20);
        alumnoInactivo = new Alumno(2L, "Ana", "Gomez", EstadoAlumno.INACTIVO.name(), 22);
    }

    @Test
    void findAllAlumnoActive() {
        when(alumnoRepository.findAllByEstado(EstadoAlumno.ACTIVO.name()))
                .thenReturn(Flux.just(alumnoActivo));
        Flux<AlumnoDto> result = alumnoService.findAll();

        StepVerifier.create(result)
                .expectNextMatches(dto -> dto.getNombre().equals("Juan"))
                .verifyComplete();
    }


    @Test
    void saveAlumnoError() {
        AlumnoDto dtoWithExistingId = new AlumnoDto(1L, "Juan", "Perez", EstadoAlumno.ACTIVO.name(), 20);
        when(alumnoRepository.findById(1L)).thenReturn(Mono.just(alumnoActivo));
        Mono<AlumnoDto> result = alumnoService.saveAlumno(Mono.just(dtoWithExistingId));
        StepVerifier.create(result)
                .expectError(ResponseStatusException.class)
                .verify();
    }
}