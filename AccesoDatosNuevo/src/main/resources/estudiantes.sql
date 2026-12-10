-- =====================================================================
-- Boletín 1 JDBC - Ejercicio 1: Estudiantes
-- SGBD: MySQL 8.x
-- Modelo:
--   ESTUDIANTE 1 --- 1 DIRECCION   (cada estudiante tiene una dirección)
--   ESTUDIANTE 1 --- N SCORE       (un estudiante tiene varias puntuaciones)
-- =====================================================================

DROP DATABASE IF EXISTS estudiantesdb;
CREATE DATABASE estudiantesdb CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE estudiantesdb;

-- ---------------------------------------------------------------------
-- Usuario de la aplicación
-- ---------------------------------------------------------------------
/*GRANT ALL PRIVILEGES ON estudiantesdb.* TO 'usuarioDam'@'%';
FLUSH PRIVILEGES;*/

-- ---------------------------------------------------------------------
-- Tablas
-- ---------------------------------------------------------------------
CREATE TABLE estudiantes (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100)  NOT NULL,
    edad        INT           NOT NULL CHECK (edad > 0),
    email       VARCHAR(150)  NOT NULL UNIQUE,
    nota_media  DECIMAL(4,2)  NOT NULL CHECK (nota_media BETWEEN 0 AND 10)
);

-- Relación 1:1 -> la FK es UNIQUE
CREATE TABLE direcciones (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    calle          VARCHAR(150) NOT NULL,
    ciudad         VARCHAR(100) NOT NULL,
    codigo_postal  VARCHAR(10)  NOT NULL,
    estudiante_id  INT          NOT NULL UNIQUE,
    CONSTRAINT fk_direccion_estudiante
        FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

-- Relación 1:N
CREATE TABLE scores (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    tipo           VARCHAR(30)  NOT NULL,   -- examen, practica, proyecto...
    puntuacion     DECIMAL(4,2) NOT NULL CHECK (puntuacion BETWEEN 0 AND 10),
    estudiante_id  INT          NOT NULL,
    CONSTRAINT fk_score_estudiante
        FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

-- ---------------------------------------------------------------------
-- Datos de ejemplo
-- ---------------------------------------------------------------------
INSERT INTO estudiantes (nombre, edad, email, nota_media) VALUES
('Ana García',      20, 'ana.garcia@mail.com',      8.50),
('Luis Pérez',      22, 'luis.perez@mail.com',      6.25),
('María López',     19, 'maria.lopez@mail.com',     9.10),
('Carlos Ruiz',     25, 'carlos.ruiz@mail.com',     4.75),
('Lucía Fernández', 21, 'lucia.fernandez@mail.com', 7.30),
('Javier Moreno',   30, 'javier.moreno@mail.com',   5.60);

INSERT INTO direcciones (calle, ciudad, codigo_postal, estudiante_id) VALUES
('Calle Sierpes 12',        'Sevilla',  '41004', 1),
('Avenida de la Paz 5',     'Sevilla',  '41019', 2),
('Calle Larios 3',          'Málaga',   '29005', 3),
('Calle Real 45',           'La Algaba','41980', 4),
('Calle Feria 20',          'Sevilla',  '41003', 5),
('Gran Vía 8',              'Granada',  '18001', 6);

INSERT INTO scores (tipo, puntuacion, estudiante_id) VALUES
('examen',   8.00, 1), ('practica', 9.00, 1), ('proyecto', 8.50, 1), ('examen',   7.50, 1),
('examen',   6.00, 2), ('practica', 6.50, 2),
('examen',   9.50, 3), ('practica', 9.00, 3), ('proyecto', 8.80, 3),
('examen',   4.00, 4), ('practica', 5.50, 4), ('practica', 4.75, 4),
('examen',   7.00, 5), ('proyecto', 7.60, 5),
('examen',   5.00, 6), ('practica', 6.20, 6), ('proyecto', 5.60, 6);


SELECT * FROM estudiantes;