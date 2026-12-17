package dao.orm;

import conexion.JpaUtil;
import jakarta.persistence.EntityManager;
import modelo.orm.LibroEntidad;

import java.util.List;

public class LibroDAOOrm {

    public List<LibroEntidad> listar() {
        try (EntityManager em = JpaUtil.abrir()) {
            return em.createQuery(
                    "SELECT l FROM LibroEntidad l ORDER BY l.id",
                    LibroEntidad.class
            ).getResultList();
        }
    }

    public LibroEntidad buscar(int id) {
        try (EntityManager em = JpaUtil.abrir()) {
            return em.find(LibroEntidad.class, id);
        }
    }

    public void insertar(LibroEntidad nuevo) {
        TransaccionesORM.ejecutar(em -> {
            nuevo.setId(null);
            em.persist(nuevo);
            return null;
        });
    }

    public boolean actualizar(LibroEntidad actualizado) {
        if (actualizado == null || actualizado.getId() == null) {
            return false;
        }

        return TransaccionesORM.ejecutar(em -> {
            LibroEntidad gestionado = em.find(
                    LibroEntidad.class, actualizado.getId());

            if (gestionado == null) {
                return false;
            }

            gestionado.setTitulo(actualizado.getTitulo());
            gestionado.setAutor(actualizado.getAutor());
            gestionado.setPrecio(actualizado.getPrecio());
            gestionado.setStock(actualizado.getStock());
            return true;
        });
    }

    public boolean eliminar(int id) {
        return TransaccionesORM.ejecutar(em -> {
            LibroEntidad gestionado = em.find(LibroEntidad.class, id);

            if (gestionado == null) {
                return false;
            }

            em.remove(gestionado);
            return true;
        });
    }

    public List<LibroEntidad> filtrar(int limite) {
        try (EntityManager em = JpaUtil.abrir()) {
            return em.createQuery(
                            "SELECT l FROM LibroEntidad l " +
                                    "WHERE l.stock < :limite " +
                                    "ORDER BY l.id",
                            LibroEntidad.class
                    ).setParameter("limite", limite)
                    .getResultList();
        }
    }

    public void traspasarStock(int origen, int destino, int cantidad) {
        if (origen == destino) {
            throw new IllegalArgumentException(
                    "El libro de origen y el de destino deben ser distintos");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser positiva");
        }

        TransaccionesORM.ejecutar(em -> {
            LibroEntidad libroOrigen = em.find(LibroEntidad.class, origen);
            LibroEntidad libroDestino = em.find(LibroEntidad.class, destino);

            if (libroOrigen == null || libroDestino == null) {
                throw new IllegalArgumentException(
                        "El libro de origen o el de destino no existe");
            }

            if (libroOrigen.getStock() < cantidad) {
                throw new IllegalStateException(
                        "No hay stock suficiente en el libro de origen");
            }

            libroOrigen.setStock(libroOrigen.getStock() - cantidad);
            libroDestino.setStock(libroDestino.getStock() + cantidad);
            return null;
        });
    }
}