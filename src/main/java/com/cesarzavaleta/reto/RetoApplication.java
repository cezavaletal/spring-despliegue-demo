package com.cesarzavaleta.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication
@EnableR2dbcRepositories(basePackages = "com.cesarzavaleta.reto")
public class RetoApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetoApplication.class, args);
    }

}
