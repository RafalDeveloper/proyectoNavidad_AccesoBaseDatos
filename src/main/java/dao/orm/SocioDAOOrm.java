package dao.orm;

import conexion.JpaUtil;
import jakarta.persistence.EntityManager;
import modelo.orm.SocioEntidad;

import java.util.List;

public class SocioDAOOrm {

    public List<SocioEntidad> listar() {
        try (EntityManager em = JpaUtil.abrir()) {
            return em.createQuery(
                    "SELECT s FROM SocioEntidad s ORDER BY s.id",
                    SocioEntidad.class
            ).getResultList();
        }
    }

    public SocioEntidad buscar(int id) {
        try (EntityManager em = JpaUtil.abrir()) {
            return em.find(SocioEntidad.class, id);
        }
    }

    public void insertar(SocioEntidad nuevo) {
        TransaccionesORM.ejecutar(em -> {
            nuevo.setId(null);
            em.persist(nuevo);
            return null;
        });
    }

    public boolean actualizar(SocioEntidad actualizado) {
        if (actualizado == null || actualizado.getId() == null) {
            return false;
        }

        return TransaccionesORM.ejecutar(em -> {
            SocioEntidad gestionado = em.find(
                    SocioEntidad.class, actualizado.getId());

            if (gestionado == null) {
                return false;
            }

            gestionado.setNombre(actualizado.getNombre());
            gestionado.setEmail(actualizado.getEmail());
            gestionado.setActivo(actualizado.isActivo());
            return true;
        });
    }

    public boolean eliminar(int id) {
        return TransaccionesORM.ejecutar(em -> {
            SocioEntidad gestionado = em.find(SocioEntidad.class, id);

            if (gestionado == null) {
                return false;
            }

            em.remove(gestionado);
            return true;
        });
    }

    public List<SocioEntidad> filtrar(String texto) {
        String patron = texto == null ? "" : texto.trim();

        try (EntityManager em = JpaUtil.abrir()) {
            return em.createQuery(
                            "SELECT s FROM SocioEntidad s " +
                                    "WHERE LOWER(s.nombre) LIKE LOWER(CONCAT('%', :texto, '%')) " +
                                    "ORDER BY s.id",
                            SocioEntidad.class
                    ).setParameter("texto", patron)
                    .getResultList();
        }
    }
}