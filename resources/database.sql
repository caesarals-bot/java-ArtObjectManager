CREATE DATABASE IF NOT EXISTS art_gallery_db;
USE art_gallery_db;

CREATE TABLE ObjetosArte (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    autor VARCHAR(50) NOT NULL,
    fecha_creacion DATE,
    estilo_artistico VARCHAR(50)
);

-- Datos de prueba (Seed Data)
INSERT INTO ObjetosArte (nombre, autor, fecha_creacion, estilo_artistico) VALUES
('La Noche Estrellada', 'Vincent van Gogh', '1889-06-01', 'Postimpresionismo'),
('Mona Lisa', 'Leonardo da Vinci', '1503-01-01', 'Renacimiento'),
('Guernica', 'Pablo Picasso', '1937-01-01', 'Cubismo'),
('La Persistencia de la Memoria', 'Salvador Dalí', '1931-01-01', 'Surrealismo');