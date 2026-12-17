-- Ejecutar conectado a libreria_marcapaginas como postgres.
BEGIN;
SET LOCAL ROLE libreria_app;
CREATE TABLE socio (
 id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL CHECK (btrim(nombre) <> ''),
 email VARCHAR(150) NOT NULL UNIQUE,
 activo BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE libro (
 id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 titulo VARCHAR(150) NOT NULL CHECK (btrim(titulo) <> ''),
 autor VARCHAR(120) NOT NULL CHECK (btrim(autor) <> ''),
 precio NUMERIC(10,2) NOT NULL CHECK (precio >= 0),
 stock INTEGER NOT NULL CHECK (stock >= 0)
);
COMMIT;
