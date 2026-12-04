package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface DetallePedidoRepository {

    // CREATED
    public void create(DetallePedido detallePedido);

    // READ POR ID
    public Optional<DetallePedido> read(Integer id);

    // READ POR NUMERO (JPQL)
    public Optional<DetallePedido> readByNumber(String numero);

    // READ ALL (JPQL)
    public List<DetallePedido> readAll();

    // UPDATE
    public void update(DetallePedido detallePedido);

    // DELETE
    public void delete(Integer id);
}
