package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface ProductoRepository {

    // Create
    public void create(Producto producto);

    // Read por id
    public Optional<Producto> read(Integer id);

    public Optional<Producto> readByNumber(String numero);

    public List<Producto> readAll();

    // Update
    public void update(Producto producto);

    // Delete
    public void delete(Integer id);
}
