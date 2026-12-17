package modelo.orm;

import jakarta.persistence.*;

@Entity
@Table(name = "socio")
public class SocioEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "activo", nullable = false)
    private boolean activo;

    public SocioEntidad() {
    }

    public SocioEntidad(Integer id, String nombre, String email, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.activo = activo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer valor) {
        this.id = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String valor) {
        this.nombre = valor;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String valor) {
        this.email = valor;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean valor) {
        this.activo = valor;
    }
}