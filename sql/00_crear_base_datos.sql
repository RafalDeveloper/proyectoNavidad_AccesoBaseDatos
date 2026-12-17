-- Ejecutar como postgres, conectado a postgres, cada sentencia por separado.
CREATE ROLE libreria_app LOGIN PASSWORD 'CambiarClaveLocal2026';
CREATE DATABASE libreria_marcapaginas OWNER libreria_app;
