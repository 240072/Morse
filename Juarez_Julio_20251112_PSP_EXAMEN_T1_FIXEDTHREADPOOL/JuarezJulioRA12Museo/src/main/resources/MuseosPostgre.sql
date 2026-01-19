--
-- Creación de la base de datos (opcional, si no existe)
-- CREATE DATABASE museos_db;
-- \c museos_db;
--

--
-- 1. Tabla de Autores (Artistas)
--
CREATE TABLE autores (
                         autor_id SERIAL PRIMARY KEY,
                         nombre_autor VARCHAR(100) NOT NULL,
                         nacionalidad VARCHAR(50),
                         fecha_nacimiento DATE,
                         fecha_defuncion DATE
);

--
-- 2. Tabla de Museos de España
--
CREATE TABLE museos (
                        museo_id SERIAL PRIMARY KEY,
                        nombre_museo VARCHAR(100) NOT NULL,
                        ciudad VARCHAR(50) NOT NULL,
                        direccion VARCHAR(150),
                        anio_fundacion INTEGER
);

--
-- 3. Tabla de Cuadros (Obras de Arte)
--
CREATE TABLE cuadros (
                         cuadro_id SERIAL PRIMARY KEY,
                         titulo VARCHAR(100) NOT NULL,
                         anio_creacion INTEGER,
                         tecnica VARCHAR(50),
                         autor_id INTEGER NOT NULL,
                         museo_id INTEGER NOT NULL,

-- Definición de claves foráneas
                         CONSTRAINT fk_autor
                             FOREIGN KEY (autor_id)
                                 REFERENCES autores (autor_id)
-- No permitir borrar un autor si tiene cuadros asociados
                                 ON DELETE RESTRICT,

                         CONSTRAINT fk_museo
                             FOREIGN KEY (museo_id)
                                 REFERENCES museos (museo_id)
-- No permitir borrar un museo si tiene cuadros asociados
                                 ON DELETE RESTRICT
);

--
-- Datos de Muestra
--

-- Insertar Autores
INSERT INTO autores (nombre_autor, nacionalidad, fecha_nacimiento, fecha_defuncion) VALUES
                                                                                        ('Diego Velázquez', 'Española', '1599-06-06', '1660-08-06'),
                                                                                        ('Francisco de Goya', 'Española', '1746-03-30', '1828-04-16'),
                                                                                        ('Pablo Picasso', 'Española', '1881-10-25', '1973-04-08'),
                                                                                        ('Salvador Dalí', 'Española', '1904-05-11', '1989-01-23');

-- Insertar Museos
INSERT INTO museos (nombre_museo, ciudad, direccion, anio_fundacion) VALUES
                                                                         ('Museo Nacional del Prado', 'Madrid', 'Calle Ruiz de Alarcón, 23', 1819),
                                                                         ('Museo Nacional Centro de Arte Reina Sofía', 'Madrid', 'Calle de Santa Isabel, 52', 1990),
                                                                         ('Museo Picasso Málaga', 'Málaga', 'Palacio de Buenavista', 2003),
                                                                         ('Teatro-Museo Dalí', 'Figueres', 'Plaça Gala i Salvador Dalí, 5', 1974);
-- Insertar Cuadros
INSERT INTO cuadros (titulo, anio_creacion, tecnica, autor_id, museo_id) VALUES
                                                                             ('Las Meninas', 1656, 'Óleo sobre lienzo', 1, 1),
                                                                             ('La rendición de Breda', 1635, 'Óleo sobre lienzo', 1, 1),
                                                                             ('Los fusilamientos del 3 de mayo', 1814, 'Óleo sobre lienzo', 2, 1),
                                                                             ('Guernica', 1937, 'Óleo sobre lienzo', 3, 2),
                                                                             ('Mujer con camisa', 1923, 'Óleo sobre lienzo', 3, 3),
                                                                             ('La persistencia de la memoria', 1931, 'Óleo sobre lienzo', 4, 2),
                                                                             ('Las hilanderas (La fábula de Aracne)', 1657, 'Óleo sobre lienzo', 1, 1),
                                                                             ('La maja vestida', 1800, 'Óleo sobre lienzo', 2, 1),
                                                                             ('Saturno devorando a su hijo', 1823, 'Fresco/Traslado a lienzo', 2, 1),
                                                                             ('Cabeza de mujer (o Busto de mujer)', 1939, 'Óleo sobre lienzo', 3, 2),
                                                                             ('Gala desnuda mirando el mar que a 18 metros aparece el presidente Lincoln', 1975, 'Óleo sobre lienzo', 4, 4);