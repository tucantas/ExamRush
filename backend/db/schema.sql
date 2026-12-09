-- Exam Rush: base de datos MariaDB
-- Ejecutar como root:   sudo mariadb < db/schema.sql
-- (crea la base de datos, el usuario y las tablas)

CREATE DATABASE IF NOT EXISTS examrush CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
CREATE USER IF NOT EXISTS 'examrush'@'localhost' IDENTIFIED BY 'examrush';
GRANT ALL PRIVILEGES ON examrush.* TO 'examrush'@'localhost';
FLUSH PRIVILEGES;

USE examrush;

-- El nombre de la tabla y de las columnas es el mismo que el de la clase y sus atributos,
-- porque el ORM (QueryHelper) genera el SQL a partir de la clase Java.
CREATE TABLE IF NOT EXISTS Jugador (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    nombre       VARCHAR(30)  NOT NULL,
    email        VARCHAR(80)  NOT NULL UNIQUE,
    passwordHash VARCHAR(64)  NOT NULL,
    saldo        DOUBLE       NOT NULL DEFAULT 100
);

CREATE TABLE IF NOT EXISTS Objeto (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(50)  NOT NULL,
    descripcion VARCHAR(200),
    precio      DOUBLE       NOT NULL,
    existencias INT          NOT NULL,
    ventaja     VARCHAR(200)
);
