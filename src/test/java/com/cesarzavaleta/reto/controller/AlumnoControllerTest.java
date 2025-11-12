package com.cesarzavaleta.reto.controller;

import com.cesarzavaleta.reto.entity.Alumno;
import com.cesarzavaleta.reto.repository.AlumnoRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

@AutoConfigureWebTestClient
@SpringBootTest
class AlumnoControllerTest {

    @Autowired
    private WebTestClient client;

    @Autowired
    private AlumnoRepository alumnoRepository;

    @BeforeEach
    void setUp() {
        alumnoRepository.deleteAll()
                .then(alumnoRepository.save(crearTestAlumno("Juan", "Perez", "ACTIVO")))
                .block();
    }

    @AfterEach
    void tearDown() {
        alumnoRepository.deleteAll().block();
    }
    @Test
    public void findAllAlumnos() {
            this.client.get()
                    .uri("/alumnos")
                    .exchange()
                    .expectStatus().is2xxSuccessful()
                    .expectHeader().contentType(MediaType.APPLICATION_JSON)
                    .expectBodyList(Alumno.class)
                    .hasSize(1);
    }


    @Test
    public void crearAlumno() {
            var dto = crearTestAlumno("Juan 2", "Perez", "ACTIVO");
            this.client.post().uri("/alumnos")
                    .bodyValue(dto)
                    .exchange()
                    .expectStatus().is2xxSuccessful()
                    .expectBody()
                    .jsonPath("$.nombre").isEqualTo("Juan 2")
                    .jsonPath("$.apellido").isEqualTo("Perez")
                    .jsonPath("$.estado").isEqualTo("ACTIVO");

    }


    private Alumno crearTestAlumno(String nombre, String apellido, String estado) {
        Alumno alumno = new Alumno();
        alumno.setNombre(nombre);
        alumno.setApellido(apellido);
        alumno.setEstado(estado);
        alumno.setEdad(20);
        return alumno;
    }
}