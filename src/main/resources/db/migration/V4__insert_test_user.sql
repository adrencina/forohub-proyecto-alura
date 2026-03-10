-- Insertar usuario de prueba (admin / 123456)
-- La clave es el hash BCrypt de '123456'
INSERT INTO usuarios (login, clave, nombre, email) 
VALUES ('admin', '$2a$10$Y50UaMFOxteibQEYfDj6C.S08Z3K6I.VbS.S2Bv4bV.2b5v4bV.2', 'Usuario de Prueba', 'admin@forohub.com');
