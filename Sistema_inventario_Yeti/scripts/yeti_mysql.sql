DROP DATABASE IF EXISTS yeti_inventario;

CREATE DATABASE yeti_inventario
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish_ci;

USE yeti_inventario;

CREATE TABLE clientes (
    id INT NOT NULL AUTO_INCREMENT,
    rut INT NOT NULL,
    nombre_completo VARCHAR(120) NOT NULL,
    telefono CHAR(9) NOT NULL,
    CONSTRAINT pk_clientes PRIMARY KEY (id),
    CONSTRAINT uq_clientes_rut UNIQUE (rut)
);

CREATE TABLE equipos (
    id INT NOT NULL AUTO_INCREMENT,
    codigo CHAR(5) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    marca VARCHAR(80) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    incluye_casco BOOLEAN NOT NULL DEFAULT FALSE,
    estado VARCHAR(20) NOT NULL DEFAULT 'Disponible',
    cliente_id INT NOT NULL,
    tipo_detalle VARCHAR(20) NOT NULL,
    incluye_complemento BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT pk_equipos PRIMARY KEY (id),
    CONSTRAINT uq_equipos_codigo UNIQUE (codigo),
    CONSTRAINT fk_equipos_cliente
        FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);