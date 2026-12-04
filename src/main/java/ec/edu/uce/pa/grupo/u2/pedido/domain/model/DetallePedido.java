package ec.edu.uce.pa.grupo.u2.pedido.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({
        @NamedQuery(name = "DetallePedido.buscarPorNumero", query = "SELECT d FROM DetallePedido d WHERE d.numero = :numero"),
        @NamedQuery(name = "DetallePedido.buscarPorProducto", query = "SELECT d FROM DetallePedido d WHERE d.producto = :producto")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "DetallePedido.buscarPorNumeroNamedNative", query = "SELECT * FROM detallePedidos d WHERE d.dtpd_numero = :numero", resultClass = DetallePedido.class),
        @NamedNativeQuery(name = "DetallePedido.buscarPorProductoNamedNative", query = "SELECT * FROM detallePedidos d WHERE d.dtpd_producto = :producto", resultClass = DetallePedido.class)
})
@Entity
@Table(name = "detallePedidos")
public class DetallePedido {

    @Id
    @SequenceGenerator(name = "dtllepdd_seq", sequenceName = "dtdp_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dtllepdd_seq")
    @Column(name = "dtpd_id")
    private Integer id;

    @Column(name = "dtpd_producto")
    private String producto;

    @Column(name = "dtpd_precio")
    private Double precio;

    @Column(name = "dtpd_cantidad")
    private Integer cantidad;

    @Column(name = "dtpd_numero")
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

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "DetallePedido [id=" + id + ", producto=" + producto + ", precio=" + precio + ", cantidad=" + cantidad
                + ", numero=" + numero + "]";
    }

}
