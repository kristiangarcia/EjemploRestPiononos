-- Script SQL para la base de datos piononos
-- Ejecutar en pgAdmin o psql

-- Crear la tabla pasteles
CREATE TABLE IF NOT EXISTS pasteles (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    sabor VARCHAR(100) NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    porciones INTEGER NOT NULL
);

-- Datos de ejemplo
INSERT INTO pasteles (nombre, sabor, precio, porciones) VALUES
    ('Tres Leches', 'Vainilla', 25.50, 12),
    ('Selva Negra', 'Chocolate', 30.00, 10),
    ('Red Velvet', 'Chocolate Rojo', 28.75, 14),
    ('Zanahoria', 'Especias', 22.00, 8);
