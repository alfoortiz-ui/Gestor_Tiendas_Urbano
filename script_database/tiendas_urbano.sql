
-- DROP DATABASE tiendas_urbano;
CREATE DATABASE tiendas_urbano;

USE tiendas_urbano;

CREATE TABLE producto (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          sku VARCHAR(15) NOT NULL UNIQUE,
                          nombre VARCHAR(100) NOT NULL,
                          costo_adquisicion DECIMAL(10,2) NOT NULL,
                          stock INT NOT NULL,
                          talla VARCHAR(10),
                          tipo_cuello VARCHAR(20),
                          tipo_manga VARCHAR(20),
                          material_exterior VARCHAR(20),
                          nivel_abrigo VARCHAR(20),
                          tipo_prenda VARCHAR(20),
                          tipo_corte VARCHAR(20),
                          id_tipo INT NOT NULL
);

CREATE TABLE tipo (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      nombre VARCHAR(30) NOT NULL
);

-- Llaves foráneas
ALTER TABLE producto ADD CONSTRAINT fk_producto_tipo FOREIGN KEY (id_tipo) REFERENCES tipo(id);

-- Datos de ejemplo opcionales
INSERT INTO tipo (nombre) VALUES ('PRENDA_SUPERIOR');
INSERT INTO tipo (nombre) VALUES ('PRENDA_EXTERIOR');
INSERT INTO tipo (nombre) VALUES ('PRENDA_INFERIOR');

INSERT INTO producto (sku, nombre, costo_adquisicion, stock, talla, tipo_cuello, tipo_manga, material_exterior, nivel_abrigo, tipo_prenda, tipo_corte, id_tipo) VALUES
-- Prendas Superiores (id_tipo = 1)
('URB-TOP-0001', 'Polera Básica Algodón', 8500, 15, 'M', 'Redondo', 'Corta', NULL, NULL, NULL, NULL, 1),
('URB-TOP-0002', 'Blusa Satinada Oficina', 14990, 4, 'S', 'Camisero', 'Larga', NULL, NULL, NULL, NULL, 1),

-- Prendas Exteriores (id_tipo = 2)
('URB-EXT-0001', 'Chaqueta Denim Clásica', 24990, 10, 'M', NULL, NULL, 'Denim', 'Medio', NULL, NULL, 2),
('URB-EXT-0002', 'Parka Térmica Invierno', 35990, 0, 'L', NULL, NULL, 'Poliéster', 'Alto', NULL, NULL, 2),

-- Prendas Inferiores (id_tipo = 3)
('URB-INF-0001', 'Pantalón Recto Clásico', 19990, 8, '40', NULL, NULL, NULL, NULL, 'Pantalón', 'Recto', 3);
