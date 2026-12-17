package modelo.orm;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "libro")
public class LibroEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "autor", nullable = false, length = 120)
    private String autor;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "stock", nullable = false)
    private int stock;

    public LibroEntidad() {
    }

    public LibroEntidad(Integer id, String titulo, String autor,
                        BigDecimal precio, int stock) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.stock = stock;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer valor) {
        this.id = valor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String valor) {
        this.titulo = valor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String valor) {
        this.autor = valor;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal valor) {
        this.precio = valor;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int valor) {
        this.stock = valor;
    }
}