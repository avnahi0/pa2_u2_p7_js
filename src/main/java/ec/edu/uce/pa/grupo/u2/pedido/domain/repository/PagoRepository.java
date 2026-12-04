package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface PagoRepository {

    // CREATED
    public void create(Pago pago);

    // READ POR ID
    public Optional<Pago> read(Integer id);

    // READ POR NUMERO (JPQL)
    public Optional<Pago> readByNumber(String numero);

    // READ ALL (JPQL)
    public List<Pago> readAll();

    // READ POR NUMERO (NATIVE QUERY)
    public Optional<Pago> readByNumberNative(String numero);

    // READ ALL (NATIVE QUERY)
    public List<Pago> readAllNative();

    // READ - NAMED QUERY
    public Optional<Pago> readByNumberNamed(String numero);

    public Optional<Pago> readByPaymentMethodNamed(String metodoPago);

    // READ - NAMED NATIVE QUERY
    public Optional<Pago> readByNumberNamedNative(String numero);

    public Optional<Pago> readByPaymentMethodNamedNative(String metodoPago);

    // UPDATE
    public void update(Pago pago);

    // DELETE
    public void delete(Integer id);

}
