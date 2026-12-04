package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;

public interface PedidoRepository {

    // Create
    public void create(Pedido pedido);

    // Read por id
    public Optional<Pedido> read(Integer id);

    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();
/* 
    public Optional<Pedido> readByNumberNative(String numero);

    public Optional<Pedido> readByNumberNamed(String numero);

    public Optional<Pedido> readByProductNamed(String producto);

    public Optional<Pedido> readByNumberNamedNative(String numero);

    public Optional<Pedido> readByProductNamedNative(String producto);

    public Optional<Pedido> readByNumberCriteria(String numero);

    public List<Pedido> readAllNative();

    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);
*/
    // Update
    public void update(Pedido pedido);

    // Delete
    public void delete(Integer id);

}