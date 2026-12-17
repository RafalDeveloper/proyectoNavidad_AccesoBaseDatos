# Librería El Marcapáginas — evaluación ORM

## Preparación de PostgreSQL con pgAdmin
1. Conectar como postgres a la base postgres. Abrir Query Tool. Ejecutar por separado las dos sentencias de sql/00_crear_base_datos.sql (autocommit activo, sin BEGIN). Cambiar la contraseña de ejemplo antes de ejecutar. Si el rol o la base ya existen, no repetir CREATE; comprobarlos y usar una instalación limpia o acordar con el docente cómo proceder.
2. Refrescar Databases y abrir Query Tool **sobre libreria_marcapaginas**, como postgres. Ejecutar sql/01_crear_esquema.sql completo. Las tablas pertenecen a libreria_app gracias a SET LOCAL ROLE.
3. En la misma base ejecutar sql/02_datos.sql una sola vez. Ejecutar sql/03_comprobar.sql: 3 socios y 5 libros. No volver a ejecutar los scripts de creación o carga sobre datos existentes.
4. Opcional: registrar una conexión pgAdmin con usuario libreria_app, host localhost, puerto 5432, base libreria_marcapaginas y la contraseña elegida; comprobar SELECT * FROM libro.
5. Abrir la carpeta que contiene pom.xml en IntelliJ, seleccionar JDK 21 o superior y recargar Maven. Configurar LIBRERIA_DB_PASSWORD con la contraseña elegida en Run > Edit Configurations para app.PruebaConexionORM y app.MainORM (o variable de entorno del sistema y reiniciar IntelliJ). No subir contraseñas reales al repositorio.
6. Completar TODO 1 y 2, ejecutar PruebaConexionORM; debe mostrar libreria_marcapaginas. Hibernate valida el esquema, no lo crea.
7. Completar TODO 3 y los DAO; ejecutar MainORM. La ventana abre antes de completar los TODO; los botones pendientes muestran errores intencionados.

## Enunciado
Implementar el mapeo JPA de SocioEntidad y LibroEntidad (tablas socio y libro, IDENTITY, columnas según SQL), registrar ambas en persistence.xml, completar JpaUtil y TransaccionesORM. Implementar los dos DAO: listar ordenado por ID, buscar por ID, insertar, actualizar mediante entidad gestionada, eliminar, y filtrar con JPQL parametrizado. El filtro de socios busca por nombre sin distinguir mayúsculas; el de libros selecciona stock estrictamente menor que el límite. Implementar traspasarStock entre dos libros como ejercicio de atomicidad: IDs distintos, cantidad positiva, ambos existentes, stock suficiente; modificar ambos en una sola transacción. No usar JDBC directo para el CRUD. No modificar la interfaz salvo mejoras justificadas.

## Pruebas y entrega
Verificar listado inicial, alta, edición, borrado de un registro de prueba, búsqueda inexistente, filtro de libros con límite 10 (4 libros inicialmente), filtro de socios con texto ANA (1 inicialmente), email duplicado rechazado, traspaso de 2 unidades del libro 1 al 2 (12/3 pasa a 10/5), traspaso inválido sin cambios. Añadir una prueba de rollback real: dentro de TransaccionesORM.ejecutar modificar un stock, llamar a flush y lanzar una RuntimeException deliberada; comprobar desde un EM nuevo que el stock no cambió. Entregar ZIP o repositorio con código, scripts y evidencias de pruebas, sin target ni credenciales reales.

## Rúbrica (10 puntos)
Mapeo y configuración JPA: 2; JpaUtil y recursos: 1; CRUD socios: 2; CRUD libros: 2; filtros JPQL: 1; transacciones y rollback: 1.5; pruebas y organización: 0.5.
