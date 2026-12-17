package conexion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Map;

public final class JpaUtil {

    private static EntityManagerFactory factoria;

    private JpaUtil() {
    }

    public static synchronized EntityManager abrir() {
        if (factoria == null || !factoria.isOpen()) {
            String contrasena = System.getenv("LIBRERIA_DB_PASSWORD");

            if (contrasena == null || contrasena.isBlank()) {
                throw new IllegalStateException(
                        "Falta la variable de entorno LIBRERIA_DB_PASSWORD");
            }

            factoria = Persistence.createEntityManagerFactory(
                    "libreriaPU",
                    Map.of("jakarta.persistence.jdbc.password", contrasena));
        }

        return factoria.createEntityManager();
    }

    public static synchronized void cerrar() {
        if (factoria != null && factoria.isOpen()) {
            factoria.close();
        }
        factoria = null;
    }
}