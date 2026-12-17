BEGIN;
SET LOCAL ROLE libreria_app;
INSERT INTO socio(nombre,email,activo) VALUES
 ('Ana Lago','ana@example.com',true),('Luis Soto','luis@example.com',true),('Eva Rey','eva@example.com',false);
INSERT INTO libro(titulo,autor,precio,stock) VALUES
 ('El faro','A. Lago',19.90,12),('La isla','M. Soto',14.50,3),('El bosque','L. Rey',22.00,8),('La ruta','P. Sol',12.90,0),('El puente','R. Paz',17.50,5);
COMMIT;
