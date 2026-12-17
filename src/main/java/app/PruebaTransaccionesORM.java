package app;

import conexion.JpaUtil;
import dao.orm.LibroDAOOrm;
import dao.orm.SocioDAOOrm;
import dao.orm.TransaccionesORM;
import jakarta.persistence.EntityManager;
import modelo.orm.LibroEntidad;
import modelo.orm.SocioEntidad;

public class PruebaTransaccionesORM {

    public static void main(String[] args) {
        LibroDAOOrm libros = new LibroDAOOrm();
        SocioDAOOrm socios = new SocioDAOOrm();

        try {
            System.out.println("=== EJ08: PRUEBA DE TRANSACCIONES ORM ===");

            LibroEntidad faroAntes = libros.buscar(1);
            LibroEntidad islaAntes = libros.buscar(2);

            comprobar(faroAntes != null, "Existe el libro 1");
            comprobar(islaAntes != null, "Existe el libro 2");

            int stockFaroAntes = faroAntes.getStock();
            int stockIslaAntes = islaAntes.getStock();
            int totalAntes = stockFaroAntes + stockIslaAntes;

            System.out.println();
            System.out.println("--- COMMIT: traspaso valido de 2 unidades ---");
            System.out.println("Antes: El faro = " + stockFaroAntes
                    + ", La isla = " + stockIslaAntes);

            libros.traspasarStock(1, 2, 2);

            LibroEntidad faroDespues = libros.buscar(1);
            LibroEntidad islaDespues = libros.buscar(2);

            System.out.println("Despues: El faro = " + faroDespues.getStock()
                    + ", La isla = " + islaDespues.getStock());

            comprobar(faroDespues.getStock() == stockFaroAntes - 2,
                    "El libro 1 pierde 2 unidades");
            comprobar(islaDespues.getStock() == stockIslaAntes + 2,
                    "El libro 2 gana 2 unidades");
            comprobar(faroDespues.getStock() + islaDespues.getStock() == totalAntes,
                    "El stock total no cambia");

            System.out.println();
            System.out.println("--- ROLLBACK: cambio con flush y fallo deliberado ---");

            int stockAntesRollback = faroDespues.getStock();
            System.out.println("Stock de El faro antes del rollback: "
                    + stockAntesRollback);

            try {
                TransaccionesORM.ejecutar(em -> {
                    LibroEntidad libro = em.find(LibroEntidad.class, 1);
                    libro.setStock(libro.getStock() + 100);
                    em.flush();
                    throw new RuntimeException(
                            "Fallo deliberado para probar el rollback");
                });
                throw new AssertionError(
                        "La transaccion deberia haber fallado");
            } catch (RuntimeException e) {
                System.out.println("Excepcion capturada: " + e.getMessage());
            }

            int stockDespuesRollback;
            try (EntityManager em = JpaUtil.abrir()) {
                LibroEntidad libro = em.find(LibroEntidad.class, 1);
                stockDespuesRollback = libro.getStock();
            }

            System.out.println("Stock de El faro despues del rollback: "
                    + stockDespuesRollback);
            comprobar(stockDespuesRollback == stockAntesRollback,
                    "El rollback deshace el cambio aunque hubo flush");

            System.out.println();
            System.out.println("--- EMAIL DUPLICADO ---");

            try {
                socios.insertar(new SocioEntidad(
                        null,
                        "Socio Duplicado",
                        "ana@example.com",
                        true
                ));
                throw new AssertionError(
                        "El email duplicado deberia haber sido rechazado");
            } catch (RuntimeException e) {
                System.out.println("Email duplicado rechazado correctamente.");
                System.out.println("Tipo de excepcion: "
                        + e.getClass().getSimpleName());
            }

            comprobar(socios.listar().size() == 3,
                    "Siguen existiendo solo los 3 socios iniciales");

            System.out.println();
            System.out.println("=== TODAS LAS COMPROBACIONES DEL EJ08 HAN PASADO ===");

        } finally {
            JpaUtil.cerrar();
        }
    }

    private static void comprobar(boolean condicion, String descripcion) {
        if (!condicion) {
            throw new AssertionError("FALLO: " + descripcion);
        }
        System.out.println("OK: " + descripcion);
    }
}