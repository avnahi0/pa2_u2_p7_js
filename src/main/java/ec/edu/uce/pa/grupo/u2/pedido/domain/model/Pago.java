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
        @NamedQuery(name = "Pago.buscarPorNumero", query = "SELECT p FROM Pago p WHERE p.numero = :numero"),
        @NamedQuery(name = "Pago.buscarPorMetodo", query = "SELECT p FROM Pago p WHERE p.metodoPago = :metodoPago")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Pago.buscarPorNumeroNamedNative", query = "SELECT * FROM pagos p WHERE p.pago_numero = :numero", resultClass = Pago.class),
        @NamedNativeQuery(name = "Pago.buscarPorMetodoNamedNative", query = "SELECT * FROM pagos p WHERE p.pago_metodoPago = :metodoPago", resultClass = Pago.class)
})
@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @SequenceGenerator(name = "pago_seq", sequenceName = "pago_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pago_seq")
    @Column(name = "pago_id") // Nombre de la columna de la base de datos
    private Integer id;

    @Column(name = "pago_metodoPago")
    private String metodoPago;

    @Column(name = "pago_monto")
    private Double monto;

    @Column(name = "pago_numero")
    private String numero;

    // GETTERS AND SETTERS
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Pago [id=" + id + ", metodoPago=" + metodoPago + ", monto=" + monto + ", numero=" + numero + "]";
    }

}
