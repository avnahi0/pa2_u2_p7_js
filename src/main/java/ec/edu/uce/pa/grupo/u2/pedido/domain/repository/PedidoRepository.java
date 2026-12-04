package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public interface PedidoRepository {

    //CREATED
    public void create(Pedido pedido);

    //READ POR ID
    public Optional<Pedido> read(Integer id);

    //READ POR ID
    public Optional<Pedido> readByNumber(String numero);
    
    //READ POR ID
    public List<Pedido> readAll(Integer id);
    
    //READ - NATIVE QUERY
    public Optional<Pedido> readByNumberNative(String numero);

    public List<Pedido> readAllNative();

    //READ - NAMED QUERY
    public Optional<Pedido> readByNumberNamed(String numero);

    //READ FOR PRODUCT
    public Optional<Pedido> readByProductNamed(String producto);

    //READ - NAMED NATIVE QUERY
    public Optional<Pedido> readByNumberNamedNative(String numero);

    //READ FOR PRODUCT
    public Optional<Pedido> readByProductNamedNative(String producto);

    // READ - CRITERIA API
    public Optional<Pedido> readByNumberCriteria(String numero);

    public List<Pedido> readAllCriteria(String numero, String producto, Double precioMinimo);

    //UPDATE
    public void update(Pedido pedido);

    //DELETE
    public void delete(Integer id);

}
