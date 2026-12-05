-- Crea la tabla del catálogo de la tienda y carga los productos iniciales.
-- Antes estos productos estaban fijos en el frontend (data/productos.ts).
CREATE TABLE producto (
    id BIGINT NOT NULL AUTO_INCREMENT,          -- Identificador único (se usa en la URL /tienda/{id}).
    nombre VARCHAR(150) NOT NULL,               -- Nombre comercial del equipo.
    descripcion TEXT NOT NULL,                  -- Descripción que se muestra en el detalle.
    categoria VARCHAR(80) NOT NULL,             -- Ej: Monitores, Laptops, Almacenamiento.
    marca VARCHAR(80) NOT NULL,                 -- Ej: Dell, Kingston.
    etiqueta VARCHAR(60) NULL,                  -- Texto destacado de la tarjeta (opcional).
    imagen VARCHAR(500) NOT NULL,               -- URL de la imagen.
    fecha_creacion DATETIME(6) NOT NULL,        -- Fecha y hora en que se agregó al catálogo.
    PRIMARY KEY (id)
);

INSERT INTO producto (nombre, descripcion, categoria, marca, etiqueta, imagen, fecha_creacion) VALUES
('Dell Monitor 27" FHD',
 'Potencia tu productividad con un monitor IPS de 27 pulgadas, conexión USB-C con Power Delivery y tasa de refresco de 100Hz, ideal para puestos de trabajo corporativos.',
 'Monitores', 'Dell', 'Soporte Service Star',
 'https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?q=80&w=500', NOW()),
('Dell Pro Intel® Core™ Ultra',
 'Productividad del futuro: laptops y workstations Dell Pro con procesadores Intel® Core™ Ultra, pensadas para desarrolladores y ejecutivos.',
 'Laptops', 'Dell', 'Partner Autorizado',
 'https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?q=80&w=500', NOW()),
('ViewSonic IFP 65" 4K',
 'Pantalla interactiva touchscreen 4K Ultra HD de 65 pulgadas para reuniones más eficaces y colaborativas.',
 'Pantallas interactivas', 'ViewSonic', 'Soporte Especializado',
 'https://images.unsplash.com/photo-1593640408182-31c70c8268f5?q=80&w=500', NOW()),
('Kingston SSD 480GB A400',
 'Acelera tu sistema con una unidad de estado sólido de 480GB, ideal para PCs y laptops corporativos.',
 'Almacenamiento', 'Kingston', 'Marca de Calidad',
 'https://images.unsplash.com/photo-1531492746076-161ca9bcad58?q=80&w=500', NOW());
