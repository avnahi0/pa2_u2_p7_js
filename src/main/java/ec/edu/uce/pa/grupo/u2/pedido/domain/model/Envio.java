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
        @NamedQuery(name = "Envio.buscarPorNumero", query = "SELECT e FROM Envio e WHERE e.numero = :numero"),
        @NamedQuery(name = "Envio.buscarPorEstado", query = "SELECT e FROM Envio e WHERE e.estado = :estado")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Envio.buscarPorNumeroNamedNative", query = "SELECT * FROM envios e WHERE e.envio_numero = :numero", resultClass = Envio.class),
        @NamedNativeQuery(name = "Envio.buscarPorEstadoNamedNative", query = "SELECT * FROM envios e WHERE e.envio_estado = :estado", resultClass = Envio.class)
})
@Entity
@Table(name = "envios")
public class Envio {

    @Id
    @SequenceGenerator(name = "envio_seq", sequenceName = "envio_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "envio_seq")
    @Column(name = "envio_id") // Nombre de la columna de la base de datos
    private Integer id;

    @Column(name = "envio_direccion")
    private String direccion;

    @Column(name = "envio_ciudad")
    private String ciudad;

    @Column(name = "envio_pais")
    private String pais;

    @Column(name = "envio_estado")
    private String estado;

    @Column(name = "envio_numero")
    private String numero;

    // GETTERS AND SETTERS
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Envio [id=" + id + ", direccion=" + direccion + ", ciudad=" + ciudad + ", pais=" + pais + ", estado="
                + estado + ", numero=" + numero + "]";
    }

}
