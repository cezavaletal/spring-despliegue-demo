package com.cesarzavaleta.reto.repository;

import com.cesarzavaleta.reto.entity.Alumno;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * The interface Alumno repository.
 */
@Repository
public interface AlumnoRepository extends ReactiveCrudRepository<Alumno, Long> {

    /**
     * Find all by estado flux.
     *
     * @param estado the estado
     * @return the flux
     */
    Flux<Alumno> findAllByEstado(String estado);
}
