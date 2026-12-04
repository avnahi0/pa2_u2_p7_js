package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.DetallePedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DetallePedidoService {

    @Inject
    private DetallePedidoRepository detallePedidoRepository;

    public void guardar(DetallePedido detallePedido) {
        this.detallePedidoRepository.create(detallePedido);
    }

    public Optional<DetallePedido> buscarPorId(Integer id) {
        return this.detallePedidoRepository.read(id);
    }

    public Optional<DetallePedido> buscarPorNumero(String numero) {
        return this.detallePedidoRepository.readByNumber(numero);
    }

    public List<DetallePedido> listarTodos() {
        return this.detallePedidoRepository.readAll();
    }

    public Optional<DetallePedido> buscarPorNumeroNative(String numero) {
        return this.detallePedidoRepository.readByNumberNative(numero);
    }

    public List<DetallePedido> listarTodoNative() {
        return this.detallePedidoRepository.readAllNative();
    }

    public Optional<DetallePedido> buscarPorNumeroNamed(String numero) {
        return this.detallePedidoRepository.readByNumberNamed(numero);
    }

    public Optional<DetallePedido> buscarPorProductoNamed(String producto) {
        return this.detallePedidoRepository.readByProductNamed(producto);
    }

    public Optional<DetallePedido> buscarPorNumeroNamedNative(String numero) {
        return this.detallePedidoRepository.readByNumberNamedNative(numero);
    }

    public Optional<DetallePedido> buscarPorProductoNamedNative(String producto) {
        return this.detallePedidoRepository.readByProductNamedNative(producto);
    }

    public void actualizar(DetallePedido detallePedido) {
        this.detallePedidoRepository.update(detallePedido);
    }

    public void eliminar(Integer id) {
        this.detallePedidoRepository.delete(id);
    }

}
