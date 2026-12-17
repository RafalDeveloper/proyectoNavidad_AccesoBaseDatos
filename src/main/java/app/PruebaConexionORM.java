package app;
import conexion.JpaUtil;
import jakarta.persistence.EntityManager;
public class PruebaConexionORM {
    public static void main(String[] args) {
        try (EntityManager em = JpaUtil.abrir()) {
            System.out.println(em.createNativeQuery("SELECT current_database()").getSingleResult());
        } finally { JpaUtil.cerrar(); }
    }
}
