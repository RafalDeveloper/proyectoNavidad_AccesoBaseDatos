# Evidencias de pruebas — Librería El Marcapáginas

Alumno: Rafal Wozniak Bebenek  
Asignatura: Acceso a datos (DAM)  
Fecha de las pruebas: 17/12/2026

## Entorno

- Java con Maven, Swing, JPA e Hibernate.
- PostgreSQL con la base de datos `libreria_marcapaginas`.
- Contraseña de la base de datos configurada mediante la variable de entorno `LIBRERIA_DB_PASSWORD`; no se incluye en el código ni en la entrega.

## Pruebas realizadas

| Prueba | Resultado esperado | Resultado obtenido |
|---|---|---|
| Conexión ORM con `PruebaConexionORM` | Imprime `libreria_marcapaginas` y termina con código 0 | Correcto |
| Listado inicial de socios | 3 socios: Ana Lago, Luis Soto y Eva Rey | Correcto |
| Listado inicial de libros | 5 libros, con El faro en stock 12 y La isla en stock 3 | Correcto |
| Buscar socio y libro por ID existente | ID 1 devuelve Ana Lago y El faro | Correcto |
| Buscar por ID inexistente | ID 999 devuelve una tabla vacía, sin error | Correcto |
| Filtro de socios con texto `ANA` | Devuelve solo Ana Lago, sin distinguir mayúsculas | Correcto |
| Filtro de libros con stock inferior a 10 | Devuelve La isla, El bosque, La ruta y El puente | Correcto |
| Alta, edición y borrado de socio de prueba | El socio se crea, se modifica y se elimina; quedan los 3 iniciales | Correcto |
| Alta, edición y borrado de libro de prueba | El libro se crea, se modifica y se elimina; quedan los 5 iniciales | Correcto |
| Email duplicado | Insertar otro socio con `ana@example.com` es rechazado | Correcto |
| Traspaso con stock insuficiente | Traspasar 999 unidades del libro 1 al 2 es rechazado y no cambia el stock | Correcto |
| Traspaso al mismo libro | Es rechazado y no cambia el stock | Correcto |
| Traspaso con cantidad cero | Es rechazado y no cambia el stock | Correcto |
| Commit en `PruebaTransaccionesORM` | Traspasar 2 unidades del libro 1 al 2: El faro pasa de 12 a 10 y La isla de 3 a 5 | Correcto |
| Rollback real | Modificar el stock, llamar a `flush()` y lanzar una excepción deliberada; al consultar con un `EntityManager` nuevo, el stock no ha cambiado | Correcto |
| Persistencia | Cerrar y reabrir `MainORM`; los datos siguen en PostgreSQL | Correcto |
| Restauración final | Traspaso inverso de 2 unidades del libro 2 al 1; El faro vuelve a 12 y La isla a 3 | Correcto |

## Capturas que acompañan a esta evidencia

- `01-consola-ej08.txt`: salida completa de la consola de `PruebaTransaccionesORM`.
- `01-consola-ej08.png`: imagen combinada con las tres partes de la consola del EJ08, separadas y etiquetadas: inicio y stock antes del commit, commit realizado e inicio del rollback, y email duplicado rechazado con el resultado final.
- `02-ventana-socios.png`: ventana principal con los 3 socios iniciales.
- `03-ventana-libros.png`: ventana principal con los 5 libros iniciales y stock 12/3 en los dos primeros.

## Notas

- `PruebaTransaccionesORM` debe ejecutarse una sola vez sobre los datos iniciales, porque el traspaso válido del commit modifica el stock de forma permanente.
- Después de ejecutarla, el stock puede restaurarse traspasando 2 unidades del libro 2 al libro 1 desde la ventana principal.
- La entrega no incluye la carpeta `target`, la carpeta `.idea` ni credenciales reales.
