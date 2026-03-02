-- Este archivo se ejecuta automáticamente al iniciar la aplicación.
-- Spring Boot lo detecta en src/main/resources/data.sql

-- Usuarios de prueba
INSERT OR IGNORE INTO usuario (id, login, password) VALUES (1, 'user', 'password');
INSERT OR IGNORE INTO usuario (id, login, password) VALUES (2, 'admin', 'admin123');

-- Estados de cambio
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (1,  'Abierto');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (2,  'En Progreso');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (3,  'En Revisión');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (4,  'Aprobado');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (5,  'Rechazado');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (6,  'Cerrado');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (7,  'Cancelado');
INSERT OR IGNORE INTO estado_cambio (id, nombre) VALUES (8,  'Pendiente de Aprobación');

-- Periodos
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (1,  'Enero 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (2,  'Febrero 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (3,  'Marzo 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (4,  'Abril 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (5,  'Mayo 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (6,  'Junio 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (7,  'Julio 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (8,  'Agosto 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (9,  'Septiembre 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (10, 'Octubre 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (11, 'Noviembre 2024');
INSERT OR IGNORE INTO periodo (id, nombre) VALUES (12, 'Diciembre 2024');
