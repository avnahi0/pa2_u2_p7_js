package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface DetallePedidoRepository {

    // Create
    public void create(DetallePedido detallePedido);

    // Read por id
    public Optional<DetallePedido> read(Integer id);

    public Optional<DetallePedido> readByNumber(String numero);

    public List<DetallePedido> readAll();

    // Update
    public void update(DetallePedido detallePedido);

    // Delete
    public void delete(Integer id);
}
