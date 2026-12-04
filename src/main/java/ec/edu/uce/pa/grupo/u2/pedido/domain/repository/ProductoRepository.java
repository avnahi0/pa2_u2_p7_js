package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface ProductoRepository {

    // CREATED
    public void create(Producto producto);

    // READ POR ID
    public Optional<Producto> read(Integer id);

    // READ POR NUMERO (JPQL)
    public Optional<Producto> readByNumber(String numero);

    // READ ALL (JPQL)
    public List<Producto> readAll();

    // READ POR NUMERO (NATIVE QUERY)
    public Optional<Producto> readByNumberNative(String numero);

    // READ ALL (NATIVE QUERY)
    public List<Producto> readAllNative();

    // READ - NAMED QUERY
    public Optional<Producto> readByNumberNamed(String numero);

    public Optional<Producto> readByNameNamed(String nombre);

    // READ - NAMED NATIVE QUERY
    public Optional<Producto> readByNumberNamedNative(String numero);

    public Optional<Producto> readByNameNamedNative(String nombre);

    // UPDATE
    public void update(Producto producto);

    // DELETE
    public void delete(Integer id);
}
