-- =====================================================================
-- Boletín 1 JDBC - Ejercicio 2: Dispositivos
-- SGBD: MySQL 8.x
-- Modelo:
--   DISPOSITIVO 1 --- N ESPECIFICACION
--   DISPOSITIVO 1 --- N VALORACION
-- =====================================================================

DROP DATABASE IF EXISTS dispositivosdb;
CREATE DATABASE dispositivosdb CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE dispositivosdb;

-- ---------------------------------------------------------------------
-- Usuario de la aplicación
-- ---------------------------------------------------------------------
/*CREATE USER IF NOT EXISTS 'usuarioDam'@'%' IDENTIFIED BY 'curso2627';
GRANT ALL PRIVILEGES ON dispositivosdb.* TO 'usuarioDam'@'%';
FLUSH PRIVILEGES;*/

-- ---------------------------------------------------------------------
-- Tablas
-- ---------------------------------------------------------------------
CREATE TABLE dispositivos (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nombre     VARCHAR(100)  NOT NULL,
    categoria  VARCHAR(50)   NOT NULL,
    precio     DECIMAL(10,2) NOT NULL CHECK (precio >= 0),
    stock      INT           NOT NULL DEFAULT 0 CHECK (stock >= 0)
);

CREATE TABLE especificaciones (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL,   -- p.ej. "Tipo WiFi"
    valor           VARCHAR(150) NOT NULL,   -- p.ej. "WiFi 6"
    dispositivo_id  INT          NOT NULL,
    CONSTRAINT fk_especificacion_dispositivo
        FOREIGN KEY (dispositivo_id) REFERENCES dispositivos(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE valoraciones (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    usuario         VARCHAR(100) NOT NULL,
    comentario      VARCHAR(500),
    puntuacion      INT          NOT NULL CHECK (puntuacion BETWEEN 1 AND 5),
    dispositivo_id  INT          NOT NULL,
    CONSTRAINT fk_valoracion_dispositivo
        FOREIGN KEY (dispositivo_id) REFERENCES dispositivos(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

-- ---------------------------------------------------------------------
-- Datos de ejemplo
-- ---------------------------------------------------------------------
INSERT INTO dispositivos (nombre, categoria, precio, stock) VALUES
('Router TP-Link Archer AX55', 'Router',     89.99, 25),
('Router ASUS RT-AX88U',       'Router',    249.90,  8),
('Portátil Lenovo IdeaPad 5',  'Portátil',  649.00, 12),
('Portátil MacBook Air M3',    'Portátil', 1299.00,  5),
('Smartphone Pixel 9',         'Móvil',     899.00, 15),
('Smartphone Galaxy A55',      'Móvil',     399.00, 30),
('Monitor LG 27UL500',         'Monitor',   279.99, 10);

INSERT INTO especificaciones (nombre, valor, dispositivo_id) VALUES
('Tipo WiFi', 'WiFi 6', 1), ('Cobertura', '120 m2', 1), ('Antenas', '4', 1),
('Tipo WiFi', 'WiFi 6', 2), ('Cobertura', '250 m2', 2), ('Puertos LAN', '8', 2),
('Procesador', 'AMD Ryzen 7 7730U', 3), ('RAM', '16 GB', 3), ('Almacenamiento', '512 GB SSD', 3),
('Procesador', 'Apple M3', 4), ('RAM', '16 GB', 4), ('Pantalla', '13,6 pulgadas', 4),
('Pantalla', '6,3 pulgadas OLED', 5), ('Almacenamiento', '128 GB', 5),
('Pantalla', '6,6 pulgadas AMOLED', 6), ('Batería', '5000 mAh', 6),
('Resolución', '3840x2160', 7), ('Panel', 'IPS', 7);

INSERT INTO valoraciones (usuario, comentario, puntuacion, dispositivo_id) VALUES
('pepe85',    'Buena cobertura en toda la casa',         5, 1),
('lauraM',    'Fácil de configurar',                      4, 1),
('techguy',   'Se calienta algo con mucho tráfico',       3, 1),
('marta_s',   'Potente pero caro',                        4, 2),
('dev_juan',  'Va fluido para programar',                 4, 3),
('ana_r',     'La batería podría durar más',              3, 3),
('carlos_g',  'Excelente rendimiento y autonomía',        5, 4),
('lucia22',   'Muy buena cámara',                         5, 5),
('rober',     'Calidad-precio imbatible',                 4, 6),
('sofia_p',   'Pantalla correcta, sonido flojo',          3, 6),
('mike',      'Colores muy buenos para el precio',        4, 7);