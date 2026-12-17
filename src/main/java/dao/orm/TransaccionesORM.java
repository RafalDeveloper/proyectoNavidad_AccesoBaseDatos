package dao.orm;

import conexion.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.function.Function;

public final class TransaccionesORM {

    private TransaccionesORM() {
    }

    public static <T> T ejecutar(Function<EntityManager, T> accion) {
        try (EntityManager em = JpaUtil.abrir()) {
            EntityTransaction transaccion = em.getTransaction();

            try {
                transaccion.begin();
                T resultado = accion.apply(em);
                transaccion.commit();
                return resultado;
            } catch (RuntimeException e) {
                if (transaccion.isActive()) {
                    transaccion.rollback();
                }
                throw e;
            }
        }
    }
}