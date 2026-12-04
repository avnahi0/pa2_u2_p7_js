package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PedidoRepository;
import ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido) {
        this.pedidoRepository.create(pedido);
    }

    public Optional<Pedido> bucarPorId(Integer id) {
        return this.pedidoRepository.read(id);
    }

    public Optional<Pedido> bucarPorNumero(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    // READ - NATIVE QUERY
    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pedidoRepository.readByNumberNative(numero);
    }

    @MedirTiempo 
    public List<Pedido> listarTodoNative() {
        return this.pedidoRepository.readAllNative();
    }

    // READ - NAMED QUERY
    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepository.readByNumberNamed(numero);
    }

    @MedirTiempo 
    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.pedidoRepository.readByProductNamed(producto);
    }

    //READ - NAMED NATIVE QUERY
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }   

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

    public Optional<Pedido> buscarPorNumeroCriteria(String numero) {
        return this.pedidoRepository.readByNumberCriteria(numero);
    }

    public List<Pedido> buscarTodosCriteria(String numero, String producto, Double precioMinimo) {
        return this.pedidoRepository.readAllCriteria(numero, producto, precioMinimo);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }
}
