-- V1__create_topics_table.sql
-- Migración inicial para crear la tabla topics

CREATE TABLE IF NOT EXISTS topics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    mensaje TEXT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) DEFAULT 'NO_RESPONDIDO',
    autor VARCHAR(100) NOT NULL,
    curso VARCHAR(100) NOT NULL
);

-- Tabla creada correctamente
-- SELECT simple para registro de versión en Flyway
SELECT 1;

