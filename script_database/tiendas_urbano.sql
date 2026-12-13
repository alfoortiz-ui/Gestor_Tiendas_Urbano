-- DROP DATABASE tiendas_urbano;
CREATE DATABASE tiendas_urbano;

USE tiendas_urbano;

CREATE TABLE producto (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          sku VARCHAR(15) NOT NULL UNIQUE,
                          nombre VARCHAR(100) NOT NULL,
                          descripcion VARCHAR(255) NOT NULL,
                          costo_adquisicion DECIMAL(10,2) NOT NULL,
                          cantidad_disponible INT NOT NULL,
                          estado VARCHAR(20) NOT NULL DEFAULT 'Disponible',
    -- Atributos propios de PrendaSuperior
                          tipo_cuello VARCHAR(20),
                          tipo_manga VARCHAR(20),
    -- Atributos propios de PrendaExterior
                          material_exterior VARCHAR(20),
                          nivel_abrigo VARCHAR(20),
    -- Llaves foráneas
                          id_tipo INT NOT NULL,
                          id_proveedor INT NOT NULL
);

CREATE TABLE tipo (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      nombre VARCHAR(30) NOT NULL
);

CREATE TABLE proveedor (
                           id INT PRIMARY KEY AUTO_INCREMENT,
                           codigo VARCHAR(15) NOT NULL UNIQUE,
                           nombre VARCHAR(100) NOT NULL,
                           correo VARCHAR(100) NOT NULL,
                           telefono VARCHAR(20) NOT NULL
);

-- Llaves foráneas
ALTER TABLE producto ADD CONSTRAINT fk_producto_tipo FOREIGN KEY (id_tipo) REFERENCES tipo(id);
ALTER TABLE producto ADD CONSTRAINT fk_producto_proveedor FOREIGN KEY (id_proveedor) REFERENCES proveedor(id);

-- Datos de ejemplo opcionales
INSERT INTO tipo (nombre) VALUES ('PRENDA_SUPERIOR');
INSERT INTO tipo (nombre) VALUES ('PRENDA_EXTERIOR');

INSERT INTO proveedor (codigo, nombre, correo, telefono) VALUES
                                                             ('PROV-0001', 'Textiles Andes SpA', 'contacto@textilesandes.cl', '+56912345678'),
                                                             ('PROV-0002', 'Importadora Moda Sur Ltda.', 'ventas@modasur.cl', '+56987654321');

INSERT INTO producto (sku, nombre, descripcion, costo_adquisicion, cantidad_disponible, estado, tipo_cuello, tipo_manga, material_exterior, nivel_abrigo, id_tipo, id_proveedor) VALUES
-- Prendas Superiores (id_tipo = 1)
('URB-TOP-0001', 'Polera Básica Algodón', 'Polera femenina corte clásico color blanco', 8500, 15, 'Disponible', 'Redondo', 'Corta', NULL, NULL, 1, 1),
('URB-TOP-0002', 'Blusa Satinada Oficina', 'Blusa elegante manga larga tono crema', 14990, 4, 'Bajo stock', 'Camisero', 'Larga', NULL, NULL, 1, 2),

-- Prendas Exteriores (id_tipo = 2)
('URB-EXT-0001', 'Chaqueta Denim Clásica', 'Chaqueta de mezclilla azul lavado medio', 24990, 10, 'Disponible', NULL, NULL, 'Mezclilla', 'Medio', 2, 1),
('URB-EXT-0002', 'Parka Térmica Invierno', 'Parka impermeable acolchada color negro', 35990, 0, 'Agotado', NULL, NULL, 'Poliéster', 'Alto', 2, 2);