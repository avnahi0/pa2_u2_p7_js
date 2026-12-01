package ec.edu.uce.pa.grupo.u2.pedido.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/*
@NamedQuery(name = "Pedido.buscarPorNumero", query = "SELECT p FROM Pedido p WHERE p.numero = :numero")// (nombre de la consulta, consulta en JPQL)
@NamedQuery(name = "Pedido.buscarPorProducto", query = "SELECT p FROM Pedido p WHERE p.producto = :producto")
*/

@NamedQueries({
        @NamedQuery(name = "Pedido.buscarPorNumero", query = "SELECT p FROM Pedido p WHERE p.numero = :numero"),
        @NamedQuery(name = "Pedido.buscarPorProducto", query = "SELECT p FROM Pedido p WHERE p.producto = :producto")
})
@Entity // Esta clase es administrada por Jakarta Persistence API
@Table(name = "pedidos") // Nombre de la tabla en la base de datos
public class Pedido {

    @Id
    @SequenceGenerator(name = "pedido_seq", sequenceName = "pedd_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_seq")
    @Column(name = "pedd_id") // Nombre de la columna de la base de datos
    private Integer id;

    @Column(name = "pedd_producto")
    private String producto;

    @Column(name = "pedd_precio")
    private Double precio;

    @Column(name = "pedd_fecha")
    private LocalDateTime fecha;

    @Column(name = "pedd_numero")
    private String numero;

    // GETTERS AND SETTERS
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    // TO STRING
    @Override
    public String toString() {
        return "Pedido [id=" + id + ", producto=" + producto + ", precio=" + precio + ", fecha=" + fecha + "]";
    }

}
