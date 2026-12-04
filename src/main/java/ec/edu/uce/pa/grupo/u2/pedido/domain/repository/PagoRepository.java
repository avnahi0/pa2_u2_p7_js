package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface PagoRepository {

    // Create
    public void create(Pago pago);

    // Read por id
    public Optional<Pago> read(Integer id);

    public Optional<Pago> readByNumber(String numero);

    public List<Pago> readAll();

    // Update
    public void update(Pago pago);

    // Delete
    public void delete(Integer id);

}
