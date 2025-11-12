DROP TABLE IF EXISTS alumnos;

CREATE TABLE alumnos(
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(255),
                        apellido VARCHAR(255),
                        estado VARCHAR(100),
                        edad INT
);
VALUES ('juan','perez','ACTIVO',21);