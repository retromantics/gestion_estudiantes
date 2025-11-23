-- SQL para crear la base de datos y tabla de prueba (MySQL)
CREATE DATABASE IF NOT EXISTS gestion_estudiantes CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE gestion_estudiantes;

CREATE TABLE IF NOT EXISTS estudiantes (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(150) NOT NULL,
  correo VARCHAR(150) NOT NULL,
  carrera VARCHAR(120) NOT NULL
);

-- Datos de ejemplo
INSERT INTO estudiantes (nombre, correo, carrera) VALUES
('María Pérez', 'maria@example.com', 'Ingeniería'),
('Juan López', 'juan@example.com', 'Medicina');
