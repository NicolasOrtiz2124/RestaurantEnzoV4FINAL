-- ============================================================
-- SCRIPT COMPLETO DE BASE DE DATOS - RestaurantEnzo
-- Motor: MySQL
-- ============================================================

-- Crear bases de datos independientes por microservicio
CREATE DATABASE IF NOT EXISTS autenticacion_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS clientes_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS empleados_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS envios_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS inventario_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS locales_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS pagos_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS pedidos_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS productos_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS reservas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- ============================================================
USE autenticacion_db;
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(50) NOT NULL
);

-- ============================================================
USE clientes_db;
CREATE TABLE IF NOT EXISTS clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255),
    telefono VARCHAR(20),
    ciudad VARCHAR(100)
);

-- ============================================================
USE empleados_db;
CREATE TABLE IF NOT EXISTS empleados (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    cargo VARCHAR(100),
    salario DECIMAL(10,2),
    correo VARCHAR(150) UNIQUE,
    turno VARCHAR(50),
    fecha_ingreso DATE,
    local_id BIGINT
);

-- ============================================================
USE envios_db;
CREATE TABLE IF NOT EXISTS envios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pedido_id BIGINT,
    direccion VARCHAR(255),
    estado VARCHAR(50),
    fecha_envio VARCHAR(50)
);

-- ============================================================
USE inventario_db;
CREATE TABLE IF NOT EXISTS inventario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    producto_id BIGINT NOT NULL,
    local_id BIGINT NOT NULL,
    stock INT NOT NULL DEFAULT 0
);

-- ============================================================
USE locales_db;
CREATE TABLE IF NOT EXISTS locales (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    direccion VARCHAR(255),
    comuna VARCHAR(100),
    horario VARCHAR(100),
    activo BOOLEAN DEFAULT TRUE
);

-- ============================================================
USE pagos_db;
CREATE TABLE IF NOT EXISTS pagos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    monto DECIMAL(10,2) NOT NULL,
    metodo_pago VARCHAR(50),
    estado VARCHAR(50),
    pedido_id BIGINT
);

-- ============================================================
USE pedidos_db;
CREATE TABLE IF NOT EXISTS pedidos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    detalle TEXT,
    total DECIMAL(10,2),
    estado VARCHAR(50)
);

-- ============================================================
USE productos_db;
CREATE TABLE IF NOT EXISTS productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT DEFAULT 0,
    categoria VARCHAR(100),
    disponible BOOLEAN DEFAULT TRUE
);

-- ============================================================
USE reservas_db;
CREATE TABLE IF NOT EXISTS reservas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha VARCHAR(20) NOT NULL,
    hora VARCHAR(10),
    cantidad_personas INT,
    cliente_id BIGINT,
    local_id BIGINT
);
