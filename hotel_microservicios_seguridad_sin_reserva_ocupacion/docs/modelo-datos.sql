-- Modelo lógico implementado. Las tablas se crean automáticamente con JPA ddl-auto=update.

CREATE TABLE hoteles (
  codigo_hotel VARCHAR(10) PRIMARY KEY,
  descripcion VARCHAR(100) NOT NULL,
  cod_ciudad VARCHAR(10) NOT NULL,
  INDEX idx_cod_ciudad (cod_ciudad)
);

CREATE TABLE categorias (
  codigo_categoria VARCHAR(10) PRIMARY KEY,
  descripcion VARCHAR(100) NOT NULL
);

CREATE TABLE habitaciones (
  codigo_habitacion VARCHAR(10) PRIMARY KEY,
  codigo_hotel VARCHAR(10) NOT NULL,
  nro_habitacion VARCHAR(10) NOT NULL,
  codigo_categoria VARCHAR(10) NOT NULL,
  capacidad_maxima INT NOT NULL,
  INDEX idx_codigo_hotel (codigo_hotel),
  INDEX idx_codigo_categoria (codigo_categoria)
);

-- Nota: codigo_hotel y codigo_categoria en habitaciones son referencias lógicas.
-- No hay FK física entre bases de datos, porque cada microservicio conserva su propio modelo y persistencia.
