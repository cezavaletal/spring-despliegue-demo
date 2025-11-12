package com.cesarzavaleta.reto.repository;

import com.cesarzavaleta.reto.entity.Alumno;
import com.cesarzavaleta.reto.enums.EstadoAlumno;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;


@AutoConfigureWebTestClient
@SpringBootTest
class AlumnoRepositoryTest {

    @Autowired
    private AlumnoRepository alumnoRepository;

    private Alumno alumnoActivo;
    private Alumno alumnoInactivo;

    @BeforeEach
    void setUp() {
        // Prepara los datos de prueba
        alumnoActivo = new Alumno(null, "Juan", "Perez", EstadoAlumno.ACTIVO.name(), 20);
        alumnoInactivo = new Alumno(null, "Ana", "Gomez", EstadoAlumno.INACTIVO.name(), 22);

        alumnoRepository.deleteAll()
                .thenMany(Flux.just(alumnoActivo, alumnoInactivo).flatMap(alumnoRepository::save))
                .doOnNext(System.out::println)
                .blockLast();
    }

    @Test
    void findAllByEstadActive() {
        Flux<Alumno> resultado = alumnoRepository.findAllByEstado(EstadoAlumno.ACTIVO.name());

        StepVerifier.create(resultado)
                .expectNextCount(1)
                .verifyComplete();
    }

}